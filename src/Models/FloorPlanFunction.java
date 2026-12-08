
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Logic of the Floor Plan screen.
 * The screen gives its components to this class, and the class makes them work.
 *
 * Table flow:  Available -> (guest assigned) -> Occupied
 *              Occupied  -> "Finished Dining"    -> Cleaning
 *              Cleaning  -> "Mark as Available"  -> Available
 */
public class FloorPlanFunction {

    // ---------- The three statuses ----------
    public static final String AVAILABLE = "Available";
    public static final String OCCUPIED  = "Occupied";
    public static final String CLEANING  = "Cleaning";

    // ---------- Guest statuses (must match the words your Guest List uses!) ----------
    // If your groupmates use other words (example "Pending"), change them here only.
    public static final String GUEST_WAITING = "Waiting";
    public static final String GUEST_SEATED  = "Seated";
    public static final String GUEST_DONE    = "Done";

    // The floor can only hold this many tables, and no table seats more than this
    public static final int MAX_TABLES   = 12;
    public static final int MAX_CAPACITY = 12;

    // The one Floor Plan of the program, so Assign Table can reach it
    private static FloorPlanFunction instance;

    public static FloorPlanFunction getInstance() {
        return instance;   // null until the Floor Plan screen is created
    }

    // ---------- Colors ----------
    private static final Color GREEN = new Color(79, 143, 63);    // Available
    private static final Color RED   = new Color(211, 70, 56);    // Occupied
    private static final Color BROWN = new Color(134, 92, 62);    // Cleaning
    private static final Color DARK  = new Color(66, 48, 33);     // selected border

    // ---------- Data of ONE table ----------
    private static class TableData {
        final String id;          // example: "T01"
        int capacity;
        String status;            // AVAILABLE, OCCUPIED or CLEANING
        String guestName = "";
        int partySize = 0;
        Guest guest = null;       // the real guest from the Guest List (null = none)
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
    private TableData selected = null;   // the table the user clicked (null = none)

    // ---------- Components of the screen ----------
    private final Component parent;                  // centers the pop-up messages
    private final JPanel pnlTables;
    private final JLabel lblTableName, lblCapacity, lblStatus;
    private final JLabel lblGuestName, lblPartySize;
    private final JComboBox<String> cmbStatus;       // Available / Occupied / Cleaning
    private boolean updatingCombo = false;           // stops the combo from reacting to our own changes
    private final JButton btnAction;                 // "Finished Dining" / "Mark as Available"
    private final JComboBox<String> cmbRemove;
    private final JTextField txtNumber, txtCapacity;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================
    public FloorPlanFunction(Component parent, JPanel pnlTables,
            JLabel lblTableName, JLabel lblCapacity, JLabel lblStatus,
            JLabel lblGuestName, JLabel lblPartySize, JComboBox<String> cmbStatus,
            JButton btnAction, JComboBox<String> cmbRemove,
            JTextField txtNumber, JTextField txtCapacity,
            JButton btnAdd, JButton btnRemove) {

        instance = this;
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
        this.txtNumber = txtNumber;
        this.txtCapacity = txtCapacity;

        lblStatus.setOpaque(true);   // so the green / red / brown badge shows

        // The status combo box: the user can pick any of the three statuses
        cmbStatus.setModel(new DefaultComboBoxModel<>(new String[]{AVAILABLE, OCCUPIED, CLEANING}));
        cmbStatus.addActionListener(e -> changeStatusFromCombo());

        // 2 columns, as many rows as needed (so new tables fit)
        pnlTables.setLayout(new GridLayout(0, 2, 10, 10));

        // Take every button already inside the table panel
        for (Component c : pnlTables.getComponents()) {
            if (c instanceof JButton) {
                JButton b = (JButton) c;
                String id = b.getText().trim();

                // Every table starts Available. A table only becomes Occupied
                // when a real guest is assigned from the Guest List.
                TableData t = new TableData(id, startingCapacity(id), AVAILABLE, b);
                tables.put(id, t);
                setupTableButton(t);
            }
        }

        refreshRemoveList();
        clearDetails();

        btnAction.addActionListener(e -> doAction());
        btnAdd.addActionListener(e -> addTable());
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
                return 4;   // any other table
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
        return AVAILABLE;
    }

    // =====================================================
    // TABLE BUTTONS
    // =====================================================
    private void setupTableButton(TableData t) {
        JButton b = t.button;
        b.setUI(new javax.swing.plaf.basic.BasicButtonUI());   // flat button: no Nimbus shine or edge
        b.setOpaque(true);
        b.setContentAreaFilled(true);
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
        t.button.setBorder(BorderFactory.createLineBorder(c, 3));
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

        lblTableName.setText("Table " + selected.id.substring(1));   // "Table 01"
        lblCapacity.setText("Capacity: " + selected.capacity);

        lblStatus.setText(status);
        lblStatus.setBackground(color);
        lblStatus.setVisible(true);

        updatingCombo = true;                 // we are changing it, not the user
        cmbStatus.setSelectedItem(status);
        updatingCombo = false;
        cmbStatus.setForeground(color);
        cmbStatus.setEnabled(true);

        // The guest is only shown while the table is occupied
        if (OCCUPIED.equals(status)) {
            if (selected.guestName.isEmpty()) {     // set to Occupied by hand, no guest yet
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
        } else {   // AVAILABLE
            lblGuestName.setText("");
            lblPartySize.setText("");
            btnAction.setText("Seat Guest");
            btnAction.setVisible(true);
        }
    }

    // Empty details box (nothing selected)
    private void clearDetails() {
        selected = null;
        lblTableName.setText("No table selected");
        lblCapacity.setText(" ");
        lblStatus.setVisible(false);
        updatingCombo = true;
        cmbStatus.setSelectedIndex(-1);       // blank
        updatingCombo = false;
        cmbStatus.setEnabled(false);          // nothing to change yet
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

        if (AVAILABLE.equals(selected.status)) {
            seatGuestAtSelectedTable();     // pick a waiting guest for this table
            return;
        }

        if (OCCUPIED.equals(selected.status)) {
            selected.status = CLEANING;     // guest is done, table needs cleaning
            if (selected.guest != null) {
                selected.guest.setStatus(GUEST_DONE);
            }
            selected.guest = null;
            selected.guestName = "";
            selected.partySize = 0;
        } else if (CLEANING.equals(selected.status)) {
            selected.status = AVAILABLE;    // cleaned, ready for the next guest
        } else {
            return;
        }

        paintTable(selected);
        showDetails();
    }

    // =====================================================
    // STATUS COMBO BOX (under "Table Status")
    // =====================================================
    private void changeStatusFromCombo() {
        if (updatingCombo || selected == null) {
            return;                           // our own change, or no table selected
        }

        String newStatus = (String) cmbStatus.getSelectedItem();
        if (newStatus == null || newStatus.equals(selected.status)) {
            return;
        }

        selected.status = newStatus;
        if (!OCCUPIED.equals(newStatus)) {    // only Occupied tables keep a guest
            selected.guest = null;
            selected.guestName = "";
            selected.partySize = 0;
        }

        paintTable(selected);
        showDetails();
    }

    // =====================================================
    // ADD TABLE
    // =====================================================
    private void addTable() {
        String numText = txtNumber.getText().trim();
        String capText = txtCapacity.getText().trim();

        if (numText.isEmpty() || capText.isEmpty()) {
            JOptionPane.showMessageDialog(parent, "Please fill in both fields.",
                    "Missing info", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int num, cap;
        try {
            num = Integer.parseInt(numText);
            cap = Integer.parseInt(capText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(parent, "Table number and capacity must be numbers.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (num <= 0 || cap <= 0) {
            JOptionPane.showMessageDialog(parent, "Numbers must be greater than 0.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (cap > MAX_CAPACITY) {
            JOptionPane.showMessageDialog(parent,
                    "A table can seat at most " + MAX_CAPACITY + " guests.",
                    "Invalid capacity", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (tables.size() >= MAX_TABLES) {
            JOptionPane.showMessageDialog(parent,
                    "The floor can only have " + MAX_TABLES + " tables.",
                    "Floor is full", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String id = String.format("T%02d", num);   // 3 -> "T03"
        if (tables.containsKey(id)) {
            JOptionPane.showMessageDialog(parent, "Table " + id + " already exists.",
                    "Duplicate", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // New tables start as Available (green)
        JButton b = new JButton(id);
        TableData t = new TableData(id, cap, AVAILABLE, b);
        tables.put(id, t);
        setupTableButton(t);

        pnlTables.add(b);
        pnlTables.revalidate();
        pnlTables.repaint();

        refreshRemoveList();
        txtNumber.setText("");
        txtCapacity.setText("");
    }

    // =====================================================
    // REMOVE TABLE
    // =====================================================
    private void removeTable() {
        String id = (String) cmbRemove.getSelectedItem();   // "T01"
        if (id == null) {
            return;
        }

        int choice = JOptionPane.showConfirmDialog(parent,
                "Remove table " + id + " permanently?", "Confirm",
                JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        TableData t = tables.remove(id);
        if (t != null) {
            pnlTables.remove(t.button);
            if (t == selected) {
                clearDetails();
            }
        }

        pnlTables.revalidate();
        pnlTables.repaint();
        refreshRemoveList();
    }

    // Rebuild the Remove dropdown from the tables that exist right now
    private void refreshRemoveList() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        for (String id : tables.keySet()) {
            model.addElement(id);   // "T01"
        }
        cmbRemove.setModel(model);
    }

    // =====================================================
    // SEAT A GUEST FROM THE GUEST LIST
    // =====================================================

    // Waiting guests whose party size is EXACTLY the table's capacity.
    // Example: a table of 4 only shows parties of 4.
    private List<Guest> guestsThatFit(int capacity) {
        List<Guest> list = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (Guest g : GuestData.getGuests()) {
            if (GUEST_WAITING.equalsIgnoreCase(g.getStatus())
                    && g.getPartySize() == capacity
                    && today.equals(g.getDate())) {
                list.add(g);
            }
        }
        return list;
    }

    private void seatGuestAtSelectedTable() {
        List<Guest> fits = guestsThatFit(selected.capacity);
        if (fits.isEmpty()) {
            JOptionPane.showMessageDialog(parent,
                    "No waiting guest has a party of " + selected.capacity + " for Table " + selected.id.substring(1)
                    + ".",
                    "No guest", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String[] choices = new String[fits.size()];
        for (int i = 0; i < fits.size(); i++) {
            Guest g = fits.get(i);
            choices[i] = g.getName() + "  -  party of " + g.getPartySize()
                    + "  (arrived " + g.getArrivalTime() + ")";
        }

        Object pick = JOptionPane.showInputDialog(parent,
                "Who will sit at Table " + selected.id.substring(1)
                + " (capacity " + selected.capacity + ")?",
                "Seat Guest", JOptionPane.PLAIN_MESSAGE, null, choices, choices[0]);
        if (pick == null) {
            return;   // Cancel
        }

        for (int i = 0; i < choices.length; i++) {
            if (choices[i].equals(pick)) {
                assignGuest(selected.id, fits.get(i));
                return;
            }
        }
    }

    // Available tables whose capacity is EXACTLY the party size (for Assign Table).
    // Example: party of 4 -> ["T03", "T04"]. Empty list = no matching table.
    public List<String> getAvailableTableIds(int partySize) {
        List<String> ids = new ArrayList<>();
        for (TableData t : tables.values()) {
            if (AVAILABLE.equals(t.status) && t.capacity == partySize) {
                ids.add(t.id);
            }
        }
        return ids;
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
        paintTable(t);
        if (t == selected) {
            showDetails();
        }
        return true;
    }

    // Same as above but with the real Guest object: also marks the guest as Seated.
    public boolean assignGuest(String tableId, Guest guest) {
        TableData t = tables.get(tableId);
        if (t == null || guest == null || guest.getPartySize() != t.capacity) {
            return false;
        }
        if (!assignGuest(tableId, guest.getName(), guest.getPartySize())) {
            return false;
        }
        t.guest = guest;
        guest.setStatus(GUEST_SEATED);
        return true;
    }

    // The Dashboard counters can call this. Example: countByStatus(FloorPlanFunction.AVAILABLE)
    public int countByStatus(String status) {
        int count = 0;
        for (TableData t : tables.values()) {
            if (t.status.equals(status)) {
                count++;
            }
        }
        return count;
    }
}

