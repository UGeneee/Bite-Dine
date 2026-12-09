package BiteDineSystem;

import javax.swing.JOptionPane;

import Models.Colors;
import Models.FileManager;
import Models.Guest;
import Models.GuestData;
import Models.FloorPlanFunction;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
/**
 *
 */
public class AssignTablePanel extends javax.swing.JPanel {

    private static final int COL_NAME_WIDTH = 280;
    private static final int COL_PARTY_WIDTH = 120;
    private static final int COL_TABLE_WIDTH = 130;
    private static final int COL_TIME_WIDTH = 160;

    /**
     * Creates new form AssignTablePanel
     */
    private FloorPlanFunction floorPlanFunction;

    public AssignTablePanel(FloorPlanFunction floorPlanFunction) {
        initComponents();

        this.floorPlanFunction = floorPlanFunction;

        jPanel1.removeAll();
        jPanel1.setLayout(new java.awt.BorderLayout(0, 5));

        javax.swing.JPanel headerPanel = new javax.swing.JPanel();
        headerPanel.setLayout(new javax.swing.BoxLayout(headerPanel, javax.swing.BoxLayout.Y_AXIS));
        headerPanel.setBackground(Colors.FP_CREAM);

        jLabel1.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        headerPanel.add(jLabel1);
        headerPanel.add(javax.swing.Box.createVerticalStrut(12));

        javax.swing.JPanel columns = new javax.swing.JPanel();
        columns.setLayout(new javax.swing.BoxLayout(columns, javax.swing.BoxLayout.X_AXIS));
        columns.setBackground(Colors.FP_CREAM);
        columns.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 6, 4, 6));

        setColumnWidth(jLabel2, COL_NAME_WIDTH, javax.swing.SwingConstants.LEFT);
        setColumnWidth(jLabel7, COL_PARTY_WIDTH, javax.swing.SwingConstants.CENTER);
        setColumnWidth(jLabel8, COL_TABLE_WIDTH, javax.swing.SwingConstants.CENTER);
        setColumnWidth(jLabel9, COL_TIME_WIDTH, javax.swing.SwingConstants.RIGHT);

        columns.add(jLabel2);
        columns.add(jLabel7);
        columns.add(jLabel8);
        columns.add(jLabel9);

        columns.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        columns.setMaximumSize(new java.awt.Dimension(
                Integer.MAX_VALUE, columns.getPreferredSize().height));

        headerPanel.add(columns);
        headerPanel.add(jSeparator1);

        jPanel2.removeAll();
        jPanel2.setLayout(new javax.swing.BoxLayout(
                jPanel2, javax.swing.BoxLayout.Y_AXIS));
        jPanel2.setBackground(Colors.FP_CREAM);

        javax.swing.JScrollPane scrollPane
                = new javax.swing.JScrollPane(jPanel2);

        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(
                javax.swing.JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(
                javax.swing.JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        scrollPane.getVerticalScrollBar().setPreferredSize(
                new java.awt.Dimension(6, 0));

        scrollPane.getVerticalScrollBar().setUI(
                new javax.swing.plaf.basic.BasicScrollBarUI() {

            @Override
            protected void configureScrollBarColors() {
                thumbColor = new java.awt.Color(66, 48, 33);
                trackColor = new java.awt.Color(240, 237, 231);
            }

            @Override
            protected javax.swing.JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }

            @Override
            protected javax.swing.JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }

            private javax.swing.JButton createZeroButton() {
                javax.swing.JButton button = new javax.swing.JButton();
                button.setPreferredSize(new java.awt.Dimension(0, 0));
                button.setMinimumSize(new java.awt.Dimension(0, 0));
                button.setMaximumSize(new java.awt.Dimension(0, 0));
                return button;
            }
        });
        scrollPane.getViewport().setBackground(Colors.FP_CREAM);

        jPanel1.add(headerPanel, java.awt.BorderLayout.NORTH);
        jPanel1.add(scrollPane, java.awt.BorderLayout.CENTER);

        setBackground(Colors.FP_CREAM);
        assignTablePanel.setBackground(Colors.FP_CREAM);

        loadGuestDropDown();
        loadTableDropDown();
        loadCurrentAssignments();
    }

    private void loadCurrentAssignments() {
        jPanel2.removeAll();

        for (String[] assignment : floorPlanFunction.getCurrentAssignments()) {
            addAssignmentRow(
                    assignment[0], // Guest name
                    Integer.parseInt(assignment[1]), // Party size
                    assignment[2], // Table ID
                    assignment[3] // Assignment time
            );
        }

        jPanel2.revalidate();
        jPanel2.repaint();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        jSeparator7 = new javax.swing.JSeparator();
        assignTablePanel = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel2 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(240, 237, 231));

        assignTablePanel.setBackground(new java.awt.Color(240, 237, 239));
        assignTablePanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(66, 48, 33), 2));
        assignTablePanel.setPreferredSize(new java.awt.Dimension(746, 356));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Select Guest");

        jComboBox1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox1.setPreferredSize(new java.awt.Dimension(20, 31));
        jComboBox1.addActionListener(this::jComboBox1ActionPerformed);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Select Available Table");

        jComboBox2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout assignTablePanelLayout = new javax.swing.GroupLayout(assignTablePanel);
        assignTablePanel.setLayout(assignTablePanelLayout);
        assignTablePanelLayout.setHorizontalGroup(
            assignTablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, assignTablePanelLayout.createSequentialGroup()
                .addGroup(assignTablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(assignTablePanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jComboBox2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, assignTablePanelLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabel5)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, assignTablePanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jComboBox1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(assignTablePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        assignTablePanelLayout.setVerticalGroup(
            assignTablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(assignTablePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(66, 48, 33));
        jLabel4.setText("Assign Table");

        jLabel3.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(115, 115, 115));
        jLabel3.setText("Assign tables to guests");

        jButton5.setBackground(new java.awt.Color(66, 48, 33));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton5.setForeground(new java.awt.Color(240, 237, 231));
        jButton5.setText("Assign Table");
        jButton5.setPreferredSize(new java.awt.Dimension(120, 32));
        jButton5.addActionListener(this::jButton5ActionPerformed);

        jPanel1.setBackground(new java.awt.Color(240, 237, 231));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(66, 48, 33), 2));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Current Table Assignments");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Guest Name");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Party");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Table");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Time Assigned");

        jPanel2.setBackground(new java.awt.Color(240, 237, 231));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setText("Name");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setText("Party");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setText("Table");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setText("Time");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jSeparator2)
                        .addContainerGap())
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel11)
                        .addGap(162, 162, 162)
                        .addComponent(jLabel12)
                        .addGap(132, 132, 132)
                        .addComponent(jLabel13)
                        .addGap(33, 33, 33))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11)
                    .addComponent(jLabel12)
                    .addComponent(jLabel13))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(45, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 208, Short.MAX_VALUE)
                        .addComponent(jLabel7)
                        .addGap(134, 134, 134)
                        .addComponent(jLabel8)
                        .addGap(88, 88, 88)
                        .addComponent(jLabel9)
                        .addGap(34, 34, 34))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel7)
                    .addComponent(jLabel9)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel3)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(assignTablePanel, javax.swing.GroupLayout.DEFAULT_SIZE, 731, Short.MAX_VALUE)
                            .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(79, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(assignTablePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(36, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        String guestName = (String) jComboBox1.getSelectedItem();
        String selectedTable = (String) jComboBox2.getSelectedItem();

        String tableId = null;

        if (selectedTable != null && !selectedTable.equals("Select Available Table")) {
            tableId = selectedTable.split(" \\| ")[0];
        }

        if (guestName == null || tableId == null || guestName.equals("Select Guest") || tableId.equals("Select Available Table")) {

            javax.swing.JOptionPane.showMessageDialog(this, "Please select a guest and table.");
            return;
        }

        for (Guest guest : GuestData.getGuests()) {
            if (guest.getName().equals(guestName)) {

                boolean assigned = floorPlanFunction.assignGuest(tableId, guestName, guest.getPartySize());

                if (assigned) {
                    if (!FileManager.updateGuestStatus(guest, "Seated")) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Unable to update guest status in the file.",
                                "Update Failed",
                                JOptionPane.ERROR_MESSAGE
                        );

                        return;
                    }

                    Dashboard dashboard = (Dashboard) javax.swing.SwingUtilities.getWindowAncestor(this);

                    if (dashboard != null) {
                        dashboard.updateGuestStatus(guest.getName(), "Seated", Colors.FP_GREEN);
                        dashboard.refreshTableCounters();
                    }

                    String time = floorPlanFunction.getAssignmentTime(tableId);

                    addAssignmentRow(guest.getName(), guest.getPartySize(), tableId, time);

                    javax.swing.JOptionPane.showMessageDialog(this, "Table assigned successfully!");

                    refreshGuestDropDown();
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Table is no longer available");
                }

                break;
            }
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        loadTableDropDown();
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void loadGuestDropDown() {
        jComboBox1.removeAllItems();
        jComboBox1.addItem("Select Guest");

        for (Guest guest : GuestData.getGuests()) {
            if (guest.getDate().equals(java.time.LocalDate.now())
                    && !guest.getStatus().equals("Seated")
                    && !guest.getStatus().equals("Finished Dining")) {
                jComboBox1.addItem(guest.getName());
            }
        }
    }

    private void loadTableDropDown() {
        jComboBox2.removeAllItems();
        jComboBox2.addItem("Select Available Table");

        String selectedGuest = (String) jComboBox1.getSelectedItem();

        if (selectedGuest == null || selectedGuest.equals("Select Guest")) {
            return;
        }

        int partySize = 0;

        for (Guest guest : GuestData.getGuests()) {
            if (guest.getName().equals(selectedGuest)
                    && guest.getDate().equals(java.time.LocalDate.now())) {
                partySize = guest.getPartySize();
                break;
            }
        }
        
        // The two condition for checking table capacity for guests
        String[] availableTables = floorPlanFunction.getAvailableTables();

        for (String table : availableTables) {
            int capacity = floorPlanFunction.getTableCapacity(table);

            if (capacity >= partySize) {
                jComboBox2.addItem(table + " | Size " + capacity);
            }
        }
    }

    public void refreshCurrentAssignments() {
        loadCurrentAssignments();
    }

    public void refreshTableDropDown() {
        loadTableDropDown();
    }

    public void refreshGuestDropDown() {
        loadGuestDropDown();
        loadTableDropDown();
    }

    private void setColumnWidth(javax.swing.JLabel label, int width, int horizontalAlignment) {
        label.setHorizontalAlignment(horizontalAlignment);
        java.awt.Dimension size = new java.awt.Dimension(width, 28);
        label.setPreferredSize(size);
        label.setMinimumSize(size);
        label.setMaximumSize(size);
    }

    private void addAssignmentRow(String guestName, int partySize, String tableId, String time) {
        javax.swing.JPanel row = new javax.swing.JPanel();
        row.setLayout(new javax.swing.BoxLayout(row, javax.swing.BoxLayout.X_AXIS));
        row.setBackground(Colors.FP_CREAM);

        javax.swing.JLabel name = new javax.swing.JLabel(guestName);
        javax.swing.JLabel party = new javax.swing.JLabel(String.valueOf(partySize));
        javax.swing.JLabel table = new javax.swing.JLabel(tableId);
        javax.swing.JLabel assignedTime = new javax.swing.JLabel(time);

        java.awt.Font font = new java.awt.Font("Segoe UI", 0, 18);
        name.setFont(font);
        party.setFont(font);
        table.setFont(font);
        assignedTime.setFont(font);

        setColumnWidth(name, COL_NAME_WIDTH, javax.swing.SwingConstants.LEFT);
        setColumnWidth(party, COL_PARTY_WIDTH, javax.swing.SwingConstants.CENTER);
        setColumnWidth(table, COL_TABLE_WIDTH, javax.swing.SwingConstants.CENTER);
        setColumnWidth(assignedTime, COL_TIME_WIDTH, javax.swing.SwingConstants.RIGHT);

        row.add(name);
        row.add(party);
        row.add(table);
        row.add(assignedTime);

        row.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 35));

        row.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, java.awt.Color.LIGHT_GRAY),
                javax.swing.BorderFactory.createEmptyBorder(0, 6, 0, 6)
        ));

        jPanel2.add(row);
        jPanel2.revalidate();
        jPanel2.repaint();
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel assignTablePanel;
    private javax.swing.JButton jButton5;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    // End of variables declaration//GEN-END:variables
}
