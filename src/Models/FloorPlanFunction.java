
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import BiteDineSystem.Dashboard;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Logic of the Floor Plan screen. The screen gives its components to this
 * class, and the class makes them work.
 *
 * Table flow: Available -> (guest assigned) -> Occupied Occupied -> "Finished
 * Dining" -> Cleaning Cleaning -> "Mark as Available" -> Available
 */
public class FloorPlanFunction {

    // ---------- The three statuses ----------
    public static final String AVAILABLE = "Available";
    public static final String OCCUPIED = "Occupied";
    public static final String CLEANING = "Cleaning";
    public static final String UNAVAILABLE = "Unavailable";

    // ---------- Colors ----------
    private static final Color GREEN = new Color(79, 143, 63); // Available
    private static final Color RED = new Color(211, 70, 56); // Occupied
    private static final Color BROWN = new Color(134, 92, 62); // Cleaning
    private static final Color DARK = new Color(66, 48, 33); // selected border

    // ---------- Data of ONE table ----------
    private static class TableData {

        final String id; // example: "T01"
        int capacity;
        String status; // AVAILABLE, OCCUPIED or CLEANING
        String guestName = "";
        int partySize = 0;
        String timeAssigned = "";
        final JButton button;

        TableData(String id, int capacity, String status, JButton button) {
            this.id = id;
            this.capacity = capacity;
            this.status = status;
            this.button = button;
        }
    }

    // All tables, in the order they were added
    private final Map<String, TableData> tables = new LinkedHashMap<>();
    private TableData selected = null; // the table the user clicked (null = none)

    // ---------- Components of the screen ----------
    private final Component parent; // centers the pop-up messages
    private final JPanel pnlTables;
    private final JLabel lblTableName, lblCapacity, lblStatus;
    private final JLabel lblGuestName, lblPartySize;
    private final JComboBox<String> cmbStatus; // Available / Occupied / Cleaning
    private boolean updatingCombo = false; // stops the combo from reacting to our own changes
    private final JButton btnAction; // "Finished Dining" / "Mark as Available"
    private final JComboBox<String> cmbRemove;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================
    public FloorPlanFunction(Component parent, JPanel pnlTables,
            JLabel lblTableName, JLabel lblCapacity, JLabel lblStatus,
            JLabel lblGuestName, JLabel lblPartySize, JComboBox<String> cmbStatus,
            JButton btnAction, JComboBox<String> cmbRemove,
            JButton btnAdd, JButton btnRemove) {

        this.parent = parent;
        this.pnlTables = pnlTables;
        this.lblTableName = lblTableName;
        this.lblCapacity = lblCapacity;
        this.lblStatus = lblStatus;
        this.lblGuestName = lblGuestName;
        this.lblPartySize = lblPartySize;
        this.cmbStatus = cmbStatus;
        this.btnAction = btnAction;
        this.cmbRemove = cmbRemove;

        lblStatus.setOpaque(true); // so the green / red / brown badge shows

        // The status combo box: the user can pick any of the three statuses
        cmbStatus.setModel(new DefaultComboBoxModel<>(new String[] { AVAILABLE, OCCUPIED, CLEANING, UNAVAILABLE }));

        cmbStatus.addActionListener(e -> {

            if (updatingCombo || selected == null) {
                return;
            }

            String newStatus = (String) cmbStatus.getSelectedItem();

            if (newStatus == null || newStatus.equals(selected.status)) {
                return;
            }

            selected.status = newStatus;

            // Clear guest information if the table is no longer occupied.
            if (!OCCUPIED.equals(newStatus)) {
                selected.guestName = "";
                selected.partySize = 0;
                selected.timeAssigned = "";
            }

            saveCurrentTables();
            paintTable(selected);
            showDetails();

            Dashboard dashboard = (Dashboard) javax.swing.SwingUtilities
                    .getWindowAncestor(parent);

            if (dashboard != null) {
                dashboard.refreshAssignTableOnly();
                dashboard.refreshTableCounters();
            }
        });

        // 2 columns, as many rows as needed (so new tables fit)
        pnlTables.setLayout(new GridLayout(0, 2, 10, 10));

        // Take every button already inside the table panel
        for (Component c : pnlTables.getComponents()) {
            if (c instanceof JButton) {
                JButton b = (JButton) c;
                String id = b.getText().trim();
                String status = statusFromColor(b.getBackground());

                TableData t = new TableData(id, startingCapacity(id), status, b);
                tables.put(id, t);
                setupTableButton(t);
            }
        }

        loadSavedTables();
        refreshRemoveList();
        clearDetails();

        btnAction.addActionListener(e -> doAction());
        btnRemove.addActionListener(e -> removeTable());
    }

    // =====================================================
    // STARTING CAPACITY OF EACH TABLE
    // =====================================================
    private int startingCapacity(String id) {
        switch (id) {
            case "T01":
            case "T02":
                return 2;
            case "T03":
            case "T04":
                return 4;
            case "T05":
            case "T06":
                return 6;
            default:
                return 4; // any other table
        }
    }

    // =====================================================
    // COLORS AND STATUS
    // =====================================================
    private Color colorOf(String status) {
        if (OCCUPIED.equals(status)) {
            return RED;
        }
        if (CLEANING.equals(status)) {
            return BROWN;
        }
        if (UNAVAILABLE.equals(status)) {
            return Colors.FP_GRAY;
        }
        return GREEN;
    }

    // Reads the starting status from the button color you set in Design view
    private String statusFromColor(Color c) {
        if (c.equals(RED)) {
            return OCCUPIED;
        }
        if (c.equals(BROWN)) {
            return CLEANING;
        }
        if (c.equals(Colors.FP_GRAY)) {
            return UNAVAILABLE;
        }
        return AVAILABLE;
    }

    // =====================================================
    // TABLE BUTTONS
    // =====================================================
    private void setupTableButton(TableData t) {
        JButton b = t.button;
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.addActionListener(e -> selectTable(t));
        paintTable(t);
    }

    // Sets the button color from the status. Dark border = selected table.
    private void paintTable(TableData t) {
        Color c = colorOf(t.status);
        t.button.setBackground(c);
    }

    private void selectTable(TableData t) {
        selected = t;
        for (TableData other : tables.values()) {
            paintTable(other);
        }
        showDetails();
    }

    // =====================================================
    // DETAILS BOX
    // =====================================================
    private void showDetails() {
        if (selected == null) {
            clearDetails();
            return;
        }

        String status = selected.status;
        Color color = colorOf(status);

        lblTableName.setText("Table " + selected.id.substring(1)); // "Table 01"
        lblCapacity.setText("Capacity: " + selected.capacity);

        lblStatus.setText(status);
        lblStatus.setBackground(color);
        lblStatus.setVisible(true);

        cmbStatus.setSelectedItem(status);
        cmbStatus.setForeground(color);
        cmbStatus.setEnabled(true);

        // The guest is only shown while the table is occupied
        if (OCCUPIED.equals(status)) {
            if (selected.guestName.isEmpty()) { // set to Occupied by hand, no guest yet
                lblGuestName.setText("No guest assigned");
                lblPartySize.setText("");
            } else {
                lblGuestName.setText(selected.guestName);
                lblPartySize.setText("Party Size: " + selected.partySize
                        + (selected.partySize == 1 ? " guest" : " guests"));
            }
            btnAction.setText("Finished Dining");
            btnAction.setVisible(true);
        } else if (CLEANING.equals(status)) {
            lblGuestName.setText("");
            lblPartySize.setText("");
            btnAction.setText("Mark as Available");
            btnAction.setVisible(true);
        } else { // AVAILABLE
            lblGuestName.setText("");
            lblPartySize.setText("");
            btnAction.setVisible(false);
        }
    }

    // Empty details box (nothing selected)
    private void clearDetails() {
        selected = null;
        lblTableName.setText("No table selected");
        lblCapacity.setText(" ");
        lblStatus.setVisible(false);
        cmbStatus.setSelectedIndex(-1);
        cmbStatus.setEnabled(false);
        lblGuestName.setText("");
        lblPartySize.setText("");
        btnAction.setVisible(false);
    }

    // =====================================================
    // THE BIG BROWN BUTTON ("Finished Dining" / "Mark as Available")
    // =====================================================
    private void doAction() {
        if (selected == null) {
            return;
        }

        // Save the guest information before clearing the table
        String finishedGuestName = selected.guestName;
        int finishedPartySize = selected.partySize;

        if (OCCUPIED.equals(selected.status)) {

            // Update the guest's status if a guest is assigned
            if (!finishedGuestName.isEmpty()) {

                for (Guest guest : GuestData.getGuests()) {

                    if (guest.getName().equals(finishedGuestName)
                            && guest.getPartySize() == finishedPartySize
                            && guest.getStatus().equals("Seated")
                            && guest.getDate().equals(LocalDate.now())) {

                        boolean saved = FileManager.updateGuestStatus(
                                guest, "Finished Dining");

                        if (!saved) {
                            JOptionPane.showMessageDialog(parent,
                                    "Could not save the guest's updated status.",
                                    "Save Error",
                                    JOptionPane.ERROR_MESSAGE);
                        }

                        break;
                    }
                }

                // Update the Dashboard guest entry
                Dashboard dashboard = (Dashboard) javax.swing.SwingUtilities
                        .getWindowAncestor(parent);

                if (dashboard != null) {
                    dashboard.updateGuestStatus(
                            finishedGuestName,
                            "Finished Dining",
                            Colors.FP_GREEN);
                }
            }

            // Change the table to Cleaning
            selected.status = CLEANING;
            selected.guestName = "";
            selected.partySize = 0;
            selected.timeAssigned = "";

        } else if (CLEANING.equals(selected.status)) {

            // Change the table to Available
            selected.status = AVAILABLE;

        } else {
            return;
        }

        saveCurrentTables();
        paintTable(selected);
        showDetails();

        Dashboard dashboard = (Dashboard) javax.swing.SwingUtilities
                .getWindowAncestor(parent);

        if (dashboard != null) {
            dashboard.refreshAssignTableOnly();
            dashboard.refreshTableCounters();
        }
    }

    // =====================================================
    // ADD TABLE
    // =====================================================
    public boolean addTable(String numText, String capText) {

        numText = numText.trim();
        capText = capText.trim();

        if (numText.isEmpty() || capText.isEmpty()) {
            JOptionPane.showMessageDialog(parent,
                    "Please fill in both fields.",
                    "Missing info", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        int num, cap;

        try {
            num = Integer.parseInt(numText);
            cap = Integer.parseInt(capText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(parent,
                    "Table number and capacity must be numbers.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (num <= 0 || cap <= 0) {
            JOptionPane.showMessageDialog(parent,
                    "Numbers must be greater than 0.",
                    "Invalid input", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        String id = String.format("T%02d", num);

        if (tables.containsKey(id)) {
            JOptionPane.showMessageDialog(parent,
                    "Table " + id + " already exists.",
                    "Duplicate", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (cap > 12) {
            JOptionPane.showMessageDialog(parent,
                    "Table capacity cannot exceed 12 seats.",
                    "Invalid Capacity", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        // New tables start as Available (green)
        JButton b = new JButton(id);
        TableData t = new TableData(id, cap, AVAILABLE, b);

        tables.put(id, t);
        setupTableButton(t);

        pnlTables.add(b);
        saveCurrentTables();

        pnlTables.revalidate();
        pnlTables.repaint();

        refreshRemoveList();

        Dashboard dashboard = (Dashboard) javax.swing.SwingUtilities
                .getWindowAncestor(parent);

        if (dashboard != null) {
            dashboard.refreshAssignTableOnly();
            dashboard.refreshTableCounters();
        }

        return true;
    }

    // =====================================================
    // REMOVE TABLE
    // =====================================================
    private void removeTable() {
        String id = (String) cmbRemove.getSelectedItem(); // "T01"
        if (id == null) {
            return;
        }
        TableData t = tables.get(id);
        if (t == null) {
            return;
        }

        // Prevent removal of occupied or cleaning tables
        if (OCCUPIED.equals(t.status) || CLEANING.equals(t.status)) {
            JOptionPane.showMessageDialog(parent,
                    "Cannot remove table " + id + " because it is currently "
                            + t.status + ".",
                    "Cannot Remove Table",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        int choice = JOptionPane.showConfirmDialog(parent,
                "Remove table " + id + " permanently?", "Confirm",
                JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        tables.remove(id);
        pnlTables.remove(t.button);

        if (t == selected) {
            clearDetails();
        }

        saveCurrentTables();
        pnlTables.revalidate();
        pnlTables.repaint();
        refreshRemoveList();

        Dashboard dashboard = (Dashboard) javax.swing.SwingUtilities.getWindowAncestor(parent);
        if (dashboard != null) {
            dashboard.refreshAssignTableOnly();
            dashboard.refreshTableCounters();
        }
    }

    // Rebuild the Remove dropdown from the tables that exist right now
    private void refreshRemoveList() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        for (String id : tables.keySet()) {
            model.addElement(id); // "T01"
        }
        cmbRemove.setModel(model);
    }

    // =====================================================
    // PUBLIC METHODS for the other screens (Assign Table, Dashboard counters)
    // =====================================================
    // Assign Table can call this when a guest gets a table.
    // Returns false if the table does not exist or is not Available.
    public boolean assignGuest(String tableId, String guestName, int partySize) {
        TableData t = tables.get(tableId);
        if (t == null || !AVAILABLE.equals(t.status)) {
            return false;
        }

        t.status = OCCUPIED;
        t.guestName = guestName;
        t.partySize = partySize;
        t.timeAssigned = java.time.LocalTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("hh:mm a"));

        saveCurrentTables();
        paintTable(t);

        if (t == selected) {
            showDetails();
        }
        return true;
    }

    // The Dashboard counters can call this. Example:
    // countByStatus(FloorPlanFunction.AVAILABLE)
    public int countByStatus(String status) {
        int count = 0;
        for (TableData t : tables.values()) {
            if (t.status.equals(status)) {
                count++;
            }
        }
        return count;
    }

    private void saveCurrentTables() {
        java.util.ArrayList<String> records = new java.util.ArrayList<>();

        for (TableData t : tables.values()) {
            records.add(
                    t.id + ","
                            + t.capacity + ","
                            + t.status + ","
                            + t.guestName + ","
                            + t.partySize + ","
                            + t.timeAssigned);
        }

        if (!FileManager.saveTables(records)) {
            JOptionPane.showMessageDialog(
                    parent,
                    "Unable to save table information.",
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadSavedTables() {
        java.util.ArrayList<String> records = FileManager.loadTables();

        // No saved tables yet — save the initial tables
        if (records.isEmpty()) {
            saveCurrentTables();
            return;
        }

        for (String record : records) {
            String[] data = record.split(",", -1);
            if (data.length != 5 && data.length != 6) {
                continue;
            }

            try {
                String id = data[0];
                int capacity = Integer.parseInt(data[1]);
                String status = data[2];
                String guestName = data[3];
                int partySize = Integer.parseInt(data[4]);

                if (capacity <= 0
                        || (!AVAILABLE.equals(status)
                                && !OCCUPIED.equals(status)
                                && !CLEANING.equals(status)
                                && !UNAVAILABLE.equals(status))) {
                    continue;
                }

                TableData table = tables.get(id);

                // Create a button if this is a dynamically added table
                if (table == null) {
                    JButton button = new JButton(id);
                    table = new TableData(id, capacity, status, button);
                    tables.put(id, table);
                    setupTableButton(table);
                    pnlTables.add(button);
                } else {
                    table.capacity = capacity;
                    table.status = status;
                }

                table.guestName = guestName;
                table.partySize = partySize;
                table.timeAssigned = data.length == 6 ? data[5] : "";
                paintTable(table);

            } catch (NumberFormatException e) {
                System.out.println("Skipping invalid table record: " + record);
            }
        }

        pnlTables.revalidate();
        pnlTables.repaint();
    }

    public int getTableCapacity(String tableId) {
        TableData table = tables.get(tableId);

        if (table == null) {
            return 0;
        }

        return table.capacity;
    }

    public String[] getAvailableTables() {
        java.util.ArrayList<String> available = new java.util.ArrayList<>();
        for (TableData t : tables.values()) {
            if (AVAILABLE.equals(t.status)) {
                available.add(t.id);
            }
        }
        return available.toArray(new String[0]);
    }

    public String getAssignmentTime(String tableId) {
        TableData table = tables.get(tableId);

        if (table == null) {
            return "";
        }

        return table.timeAssigned;
    }

    public java.util.ArrayList<String[]> getCurrentAssignments() {
        java.util.ArrayList<String[]> assignments = new java.util.ArrayList<>();

        for (TableData table : tables.values()) {
            if (OCCUPIED.equals(table.status) && !table.guestName.isEmpty()) {

                assignments.add(new String[] {
                        table.guestName,
                        String.valueOf(table.partySize),
                        table.id,
                        table.timeAssigned
                });
            }
        }

        return assignments;
    }
}
