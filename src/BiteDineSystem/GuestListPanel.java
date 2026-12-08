/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package BiteDineSystem;

import Models.Colors;
import Models.Guest;
import Models.GuestData;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;

/**
 *
 * @author Jason Yuri
 */
public class GuestListPanel extends javax.swing.JPanel {

    /**
     * Creates new form GuestListPanel
     */
    private JPanel guestEntriesPanel;

    private static final int COL_NAME_WIDTH = 270;
    private static final int COL_PARTY_WIDTH = 180;
    private static final int COL_DATE_WIDTH = 250;

    public GuestListPanel() {
        initComponents();

        setBackground(Colors.FP_CREAM);
        guestPanelList.setBackground(Colors.FP_CREAM);
        listGuest.setBackground(Colors.FP_CREAM);
        add(guestPanelList, BorderLayout.CENTER);

        setupGuestList();
        loadguestList();
        setupSearch();
        guestPanelList.setBorder(BorderFactory.createLineBorder(Colors.FP_BROWN, 2));

    }

    // Sets up the scrollable guest list
    private void setupGuestList() {

        // Container for dynamically generated guest entries
        guestEntriesPanel = new JPanel();
        guestEntriesPanel.setLayout(
                new BoxLayout(guestEntriesPanel, BoxLayout.Y_AXIS));
        guestEntriesPanel.setBackground(Colors.FP_CREAM);

        // Scroll pane
        JScrollPane guestScrollPane = new JScrollPane(guestEntriesPanel);
        guestScrollPane.setBorder(BorderFactory.createLineBorder(Colors.FP_RED, 2));

        guestScrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        guestScrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        guestScrollPane.setBorder(null);
        guestScrollPane.getViewport().setBackground(Colors.FP_CREAM);
        guestScrollPane.getVerticalScrollBar().setUnitIncrement(16);

        // Match row alignments: LEFT, CENTER, RIGHT
        setColumnWidth(tGName, COL_NAME_WIDTH, SwingConstants.LEFT);
        setColumnWidth(tParty, COL_PARTY_WIDTH, SwingConstants.CENTER);
        setColumnWidth(tDate, COL_DATE_WIDTH, SwingConstants.CENTER);

        // Header row
        JPanel headerRow = new JPanel();
        headerRow.setLayout(new BoxLayout(headerRow, BoxLayout.X_AXIS));
        headerRow.setBackground(Colors.FP_CREAM);

        int scrollBarWidth = guestScrollPane.getVerticalScrollBar().getPreferredSize().width;
        headerRow.setBorder(
                BorderFactory.createEmptyBorder(5, 8, 5, 8 + scrollBarWidth));

        headerRow.add(tGName);
        headerRow.add(tParty);
        headerRow.add(tDate);

        headerRow.setPreferredSize(new Dimension(0, 35));
        headerRow.setMinimumSize(new Dimension(0, 35));
        headerRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        headerRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        gSeparator1.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Header container
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(Colors.FP_CREAM);

        headerPanel.add(headerRow);
        headerPanel.add(gSeparator1);

        // Rebuild the main guest list panel
        guestPanelList.removeAll();
        guestPanelList.setLayout(new BorderLayout());

        guestPanelList.add(headerPanel, BorderLayout.NORTH);
        guestPanelList.add(guestScrollPane, BorderLayout.CENTER);

        guestPanelList.revalidate();
        guestPanelList.repaint();
    }

    // Sets the width and alignment of a label
    private void setColumnWidth(JLabel label, int width, int alignment) {
        Dimension size = new Dimension(width, label.getPreferredSize().height);
        label.setPreferredSize(size);
        label.setMinimumSize(size);
        label.setMaximumSize(size);
        label.setHorizontalAlignment(alignment);
    }

    // Loads all saved guests
    public void loadguestList() {

        guestEntriesPanel.removeAll();

        String searchText = searchField.getText()
                .trim()
                .toLowerCase();

        for (Guest guest : GuestData.getGuests()) {

            String guestName = guest.getName().toLowerCase();

            if (guestName.contains(searchText)) {

                addGuestEntry(
                        guest.getName(),
                        guest.getPartySize(),
                        guest.getDate().toString()
                );
            }
        }

        guestEntriesPanel.revalidate();
        guestEntriesPanel.repaint();
    }

    // Creates an individual guest row
    private void addGuestEntry(
            String name, int partySize, String date) {

        // Guest row
        JPanel guestRow = new JPanel();

        guestRow.setLayout(new BoxLayout(
                guestRow, BoxLayout.X_AXIS));

        guestRow.setBackground(Colors.FP_CREAM);

        guestRow.setBorder(
                BorderFactory.createEmptyBorder(5, 8, 5, 8));

        // Guest information
        JLabel nameLabel = new JLabel(name);
        JLabel partyLabel = new JLabel(String.valueOf(partySize));
        JLabel dateLabel = new JLabel(date);

        Font rowFont = new Font("Segoe UI", Font.PLAIN, 18);

        nameLabel.setFont(rowFont);
        partyLabel.setFont(rowFont);
        dateLabel.setFont(rowFont);

        setColumnWidth(nameLabel, COL_NAME_WIDTH, SwingConstants.LEFT);
        setColumnWidth(partyLabel, COL_PARTY_WIDTH, SwingConstants.CENTER);
        setColumnWidth(dateLabel, COL_DATE_WIDTH, SwingConstants.CENTER);

        guestRow.add(nameLabel);
        guestRow.add(partyLabel);
        guestRow.add(dateLabel);

        // Fixed row height
        guestRow.setPreferredSize(new Dimension(0, 40));
        guestRow.setMinimumSize(new Dimension(0, 40));
        guestRow.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 40));

        guestRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Separator
        JSeparator separator = new JSeparator(SwingConstants.HORIZONTAL);

        separator.setForeground(Colors.FP_BROWN);
        separator.setBackground(Colors.FP_BROWN);

        separator.setPreferredSize(new Dimension(0, 2));
        separator.setMinimumSize(new Dimension(0, 2));
        separator.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 2));

        separator.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Add newest entries at the top
        guestEntriesPanel.add(separator, 0);
        guestEntriesPanel.add(guestRow, 0);
    }

    private void setupSearch() {

        searchField.getDocument().addDocumentListener(
                new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                loadguestList();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                loadguestList();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                loadguestList();
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame frame = new javax.swing.JFrame("Guest Lists");

            frame.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 600);
            frame.setLocationRelativeTo(null);

            frame.add(new GuestListPanel());

            frame.setVisible(true);
        });
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        guestPanelList = new javax.swing.JPanel();
        gSeparator1 = new javax.swing.JSeparator();
        tGName = new javax.swing.JLabel();
        tParty = new javax.swing.JLabel();
        tDate = new javax.swing.JLabel();
        listGuest = new javax.swing.JPanel();
        listName = new javax.swing.JLabel();
        listParty = new javax.swing.JLabel();
        listDate = new javax.swing.JLabel();
        gSeparator2 = new javax.swing.JSeparator();
        searchField = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();

        setPreferredSize(new java.awt.Dimension(807, 586));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Guest Lists");

        jLabel2.setForeground(new java.awt.Color(67, 32, 18));
        jLabel2.setText("History of Guests");

        tGName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        tGName.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        tGName.setText("Guest Name");
        tGName.setToolTipText("");

        tParty.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        tParty.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        tParty.setText("Total Party");
        tParty.setToolTipText("");

        tDate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        tDate.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        tDate.setText("Date");

        listName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        listName.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        listName.setText("Name");

        listParty.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        listParty.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        listParty.setText("Party");

        listDate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        listDate.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        listDate.setText("Date");

        javax.swing.GroupLayout listGuestLayout = new javax.swing.GroupLayout(listGuest);
        listGuest.setLayout(listGuestLayout);
        listGuestLayout.setHorizontalGroup(
            listGuestLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(listGuestLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(listGuestLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(gSeparator2)
                    .addGroup(listGuestLayout.createSequentialGroup()
                        .addComponent(listName, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 131, Short.MAX_VALUE)
                        .addComponent(listParty, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(135, 135, 135)
                        .addComponent(listDate, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        listGuestLayout.setVerticalGroup(
            listGuestLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(listGuestLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(listGuestLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(listName)
                    .addComponent(listParty)
                    .addComponent(listDate))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(gSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(422, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout guestPanelListLayout = new javax.swing.GroupLayout(guestPanelList);
        guestPanelList.setLayout(guestPanelListLayout);
        guestPanelListLayout.setHorizontalGroup(
            guestPanelListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(guestPanelListLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(guestPanelListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(gSeparator1)
                    .addGroup(guestPanelListLayout.createSequentialGroup()
                        .addComponent(tGName)
                        .addGap(156, 156, 156)
                        .addComponent(tParty)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(tDate))
                    .addGroup(guestPanelListLayout.createSequentialGroup()
                        .addComponent(listGuest, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        guestPanelListLayout.setVerticalGroup(
            guestPanelListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(guestPanelListLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(guestPanelListLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tGName)
                    .addComponent(tParty)
                    .addComponent(tDate))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(gSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(listGuest, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        searchField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                searchFieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                searchFieldFocusLost(evt);
            }
        });
        searchField.addActionListener(this::searchFieldActionPerformed);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("Search");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(guestPanelList, javax.swing.GroupLayout.PREFERRED_SIZE, 745, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(searchField, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(167, 167, 167))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(searchField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(9, 9, 9)
                .addComponent(guestPanelList, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void searchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchFieldActionPerformed

    private void searchFieldFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_searchFieldFocusGained

    }//GEN-LAST:event_searchFieldFocusGained

    private void searchFieldFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_searchFieldFocusLost

    }//GEN-LAST:event_searchFieldFocusLost


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JSeparator gSeparator1;
    private javax.swing.JSeparator gSeparator2;
    private javax.swing.JPanel guestPanelList;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel listDate;
    private javax.swing.JPanel listGuest;
    private javax.swing.JLabel listName;
    private javax.swing.JLabel listParty;
    private javax.swing.JTextField searchField;
    private javax.swing.JLabel tDate;
    private javax.swing.JLabel tGName;
    private javax.swing.JLabel tParty;
    // End of variables declaration//GEN-END:variables
}
