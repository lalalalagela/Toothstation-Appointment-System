import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;




public class B1_AdminHome extends javax.swing.JFrame {

    public B1_AdminHome() {
        setContentPane(new backgroundPanel("/images/backgroundImage.png"));
        initComponents();
        setLocationRelativeTo(null);
        loadUsers();
        addRightClickMenu();
        loadOncomingAppointments();
        addRightClickMenuToOncomingTable();
        
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dentistAccs = new javax.swing.JScrollPane();
        TABLEdentistaccounts = new javax.swing.JTable();
        TXTdentistaccounts = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        TXTdentistaccounts1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        oncomingTable = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        BTNLogout = new javax.swing.JButton();
        BTNadduser = new javax.swing.JButton();
        BTNviewarchive = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        BTNaddappointment = new javax.swing.JButton();
        sideLogo = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        BTNfinishedapts = new javax.swing.JButton();
        BTNhome = new javax.swing.JButton();
        ViewUserAccounts = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        dentistAccs.setBackground(new java.awt.Color(172, 207, 224));
        dentistAccs.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 153, 153)));

        TABLEdentistaccounts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Username", "First Name", "Last Name", "Middle Name", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, true, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TABLEdentistaccounts.getTableHeader().setReorderingAllowed(false);
        dentistAccs.setViewportView(TABLEdentistaccounts);

        TXTdentistaccounts.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        TXTdentistaccounts.setText("Secretary Accounts:");

        jPanel4.setBackground(new java.awt.Color(0, 102, 102));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 25, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        TXTdentistaccounts1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        TXTdentistaccounts1.setText("Appointments:");

        oncomingTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Apt_ID", "Date", "Time", "First Name", "Last Name", "M.I.", "Contact", "Service"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(oncomingTable);

        jPanel1.setBackground(new java.awt.Color(0, 102, 102));
        jPanel1.addHierarchyListener(new java.awt.event.HierarchyListener() {
            public void hierarchyChanged(java.awt.event.HierarchyEvent evt) {
                jPanel1HierarchyChanged(evt);
            }
        });

        BTNLogout.setBackground(new java.awt.Color(0, 102, 102));
        BTNLogout.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        BTNLogout.setForeground(new java.awt.Color(255, 255, 255));
        BTNLogout.setText("Logout");
        BTNLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNLogoutActionPerformed(evt);
            }
        });

        BTNadduser.setBackground(new java.awt.Color(0, 127, 127));
        BTNadduser.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNadduser.setForeground(new java.awt.Color(255, 255, 255));
        BTNadduser.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/addUser (1).png"))); // NOI18N
        BTNadduser.setText("Add Secretary");
        BTNadduser.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        BTNadduser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNadduserActionPerformed(evt);
            }
        });

        BTNviewarchive.setBackground(new java.awt.Color(0, 127, 127));
        BTNviewarchive.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNviewarchive.setForeground(new java.awt.Color(255, 255, 255));
        BTNviewarchive.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/AdminViewArchive.png"))); // NOI18N
        BTNviewarchive.setText("Archived Accounts");
        BTNviewarchive.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        BTNviewarchive.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNviewarchiveActionPerformed(evt);
            }
        });

        BTNaddappointment.setBackground(new java.awt.Color(0, 127, 127));
        BTNaddappointment.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNaddappointment.setForeground(new java.awt.Color(255, 255, 255));
        BTNaddappointment.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/addAptAdmin.png"))); // NOI18N
        BTNaddappointment.setText("Add Appointment");
        BTNaddappointment.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        BTNaddappointment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNaddappointmentActionPerformed(evt);
            }
        });

        sideLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sidepanellogo1.png"))); // NOI18N
        sideLogo.setToolTipText("");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("DENTAL CLINIC");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("TOOTHSTATION");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(204, 204, 204));
        jLabel3.setText("ADMIN");

        BTNfinishedapts.setBackground(new java.awt.Color(0, 127, 127));
        BTNfinishedapts.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNfinishedapts.setForeground(new java.awt.Color(255, 255, 255));
        BTNfinishedapts.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/AdminViewApt.png"))); // NOI18N
        BTNfinishedapts.setText("View Appointments");
        BTNfinishedapts.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        BTNfinishedapts.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNfinishedaptsActionPerformed(evt);
            }
        });

        BTNhome.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNhome.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/adminHome.png"))); // NOI18N
        BTNhome.setText("Home");
        BTNhome.setBorder(null);
        BTNhome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNhomeActionPerformed(evt);
            }
        });

        ViewUserAccounts.setBackground(new java.awt.Color(0, 127, 127));
        ViewUserAccounts.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ViewUserAccounts.setForeground(new java.awt.Color(255, 255, 255));
        ViewUserAccounts.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/addUser (1).png"))); // NOI18N
        ViewUserAccounts.setText("View Accounts");
        ViewUserAccounts.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        ViewUserAccounts.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ViewUserAccountsActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(BTNaddappointment, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addGap(65, 65, 65))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(BTNLogout)
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(BTNfinishedapts, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(BTNviewarchive, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(BTNadduser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSeparator2)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(sideLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel2)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(BTNhome, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))))
                .addContainerGap(15, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSeparator3)
                .addContainerGap())
            .addComponent(ViewUserAccounts, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sideLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 19, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BTNhome, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addComponent(BTNadduser, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ViewUserAccounts, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BTNviewarchive, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BTNaddappointment, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BTNfinishedapts, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BTNLogout)
                .addGap(14, 14, 14))
        );

        jPanel2.setBackground(new java.awt.Color(0, 102, 102));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 8, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(TXTdentistaccounts1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator4))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(TXTdentistaccounts)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator1))
                    .addComponent(dentistAccs, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 727, Short.MAX_VALUE)
                    .addComponent(jScrollPane2))
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(TXTdentistaccounts)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(dentistAccs, javax.swing.GroupLayout.DEFAULT_SIZE, 194, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(TXTdentistaccounts1)
                    .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BTNLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNLogoutActionPerformed
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Confirm Logout", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            new A_LoginPage().setVisible(true); // assuming your login form is named LoginPage
            dispose();}
    }//GEN-LAST:event_BTNLogoutActionPerformed

    private void BTNadduserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNadduserActionPerformed
        B2_AddUser addUserForm = new B2_AddUser();
        addUserForm.setVisible(true);
        dispose();
    }//GEN-LAST:event_BTNadduserActionPerformed

    private void BTNviewarchiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNviewarchiveActionPerformed
        B3_ViewArchivedUser archiveForm = new B3_ViewArchivedUser();
        archiveForm.setVisible(true);
        dispose();
    }//GEN-LAST:event_BTNviewarchiveActionPerformed

    private void BTNaddappointmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNaddappointmentActionPerformed
        B4_AddAppointment addAptForm1 = new B4_AddAppointment();
        addAptForm1.setVisible(true);
        dispose();
    }//GEN-LAST:event_BTNaddappointmentActionPerformed

    private void BTNfinishedaptsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNfinishedaptsActionPerformed
        B6_FinishedAppointments finishapts = new B6_FinishedAppointments();
        finishapts.setVisible(true);
        dispose();
    }//GEN-LAST:event_BTNfinishedaptsActionPerformed

    private void BTNhomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNhomeActionPerformed
        B1_AdminHome adminHomepage = new B1_AdminHome();
        adminHomepage.show();
        dispose();
    }//GEN-LAST:event_BTNhomeActionPerformed

    private void jPanel1HierarchyChanged(java.awt.event.HierarchyEvent evt) {//GEN-FIRST:event_jPanel1HierarchyChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanel1HierarchyChanged

    private void ViewUserAccountsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewUserAccountsActionPerformed
        B7_ViewUserAccounts userAccounts = new B7_ViewUserAccounts();
        userAccounts.show();
        dispose();
    }//GEN-LAST:event_ViewUserAccountsActionPerformed
    
    private void loadUsers() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT username, first_name, last_name, middle_name, status FROM secretary_accounts WHERE status='Active'";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) TABLEdentistaccounts.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                Object[] row = {
                    rs.getString("username"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("middle_name"),
                    rs.getString("status")
                };
                model.addRow(row);
            }

            rs.close();
            pst.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading user accounts: " + e.getMessage());
        }
    }

    private void addRightClickMenu() {
        // === Right-click popup menu ===
        JPopupMenu popupMenu = new JPopupMenu();
        JMenuItem updateItem = new JMenuItem("Update");
        JMenuItem archiveItem = new JMenuItem("Archive"); // renamed from deleteItem

        popupMenu.add(updateItem);
        popupMenu.add(archiveItem);

        // Attach popup to the table
        TABLEdentistaccounts.setComponentPopupMenu(popupMenu);

        // Select the row that was right-clicked
        TABLEdentistaccounts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent e) {
                int row = TABLEdentistaccounts.rowAtPoint(e.getPoint());
                if (row >= 0 && row < TABLEdentistaccounts.getRowCount()) {
                    TABLEdentistaccounts.setRowSelectionInterval(row, row);
                }
            }
        });

        // === Archive User ===
        archiveItem.addActionListener(e -> {
            int row = TABLEdentistaccounts.getSelectedRow();
            if (row == -1) return;

            String username = TABLEdentistaccounts.getValueAt(row, 0).toString();
            int confirm = JOptionPane.showConfirmDialog(null, "Archive user '" + username + "'?", "Confirm Archive", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try (Connection conn = DatabaseConnection.getConnection()) {
                    String sql = "UPDATE secretary_accounts SET status='Archived' WHERE username=?";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, username);
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "User archived successfully!");
                    loadUsers(); // refresh table
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error archiving user: " + ex.getMessage());
                }
            }
        });

        // === Update User ===
        updateItem.addActionListener(e -> {
            int row = TABLEdentistaccounts.getSelectedRow();
            if (row == -1) return;

            String username = TABLEdentistaccounts.getValueAt(row, 0).toString();
            String firstName = TABLEdentistaccounts.getValueAt(row, 1).toString();
            String lastName = TABLEdentistaccounts.getValueAt(row, 2).toString();
            String middleName = TABLEdentistaccounts.getValueAt(row, 3).toString();

            JTextField fNameField = new JTextField(firstName);
            JTextField mNameField = new JTextField(middleName);
            JTextField lNameField = new JTextField(lastName);
            JPasswordField passwordField = new JPasswordField();

            Object[] form = {
                "First Name:", fNameField,
                "Middle Name:", mNameField,
                "Last Name:", lNameField,
                "Password (leave blank to keep current):", passwordField
            };

            int result = JOptionPane.showConfirmDialog(null, form, "Update User: " + username, JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                try (Connection conn = DatabaseConnection.getConnection()) {
                    String sql;
                    if (passwordField.getPassword().length == 0) {
                        sql = "UPDATE secretary_accounts SET first_name=?, middle_name=?, last_name=? WHERE username=?";
                    } else {
                        sql = "UPDATE secretary_accounts SET first_name=?, middle_name=?, last_name=?, password=? WHERE username=?";
                    }

                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, fNameField.getText());
                    ps.setString(2, mNameField.getText());
                    ps.setString(3, lNameField.getText());

                    if (passwordField.getPassword().length == 0) {
                        ps.setString(4, username);
                    } else {
                        ps.setString(4, new String(passwordField.getPassword()));
                        ps.setString(5, username);
                    }

                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "User updated successfully!");
                    loadUsers();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error updating user: " + ex.getMessage());
                }
            }
        });


    }

//-----------------------APPOINTMENTS ----------------------------------
    
    private void loadOncomingAppointments() {
        DefaultTableModel model = (DefaultTableModel) oncomingTable.getModel();
        model.setRowCount(0); // Clear existing rows

        try {
            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT DISTINCT a.appointment_id, a.apt_date, a.timeslot, \n" +
                        "       p.first_name, p.last_name, p.middle, p.contact, s.service_name\n" +
                        "FROM appointments a\n" +
                        "JOIN patients p ON a.patient_id = p.patient_id\n" +
                        "JOIN services s ON a.service_id = s.service_id\n" +
                        "WHERE a.apt_date >= CURDATE()\n" +
                        "ORDER BY a.apt_date, a.timeslot";




            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Object[] row = new Object[8];
                row[0] = rs.getInt("appointment_id"); // hidden column
                row[1] = rs.getDate("apt_date");
                row[2] = rs.getString("timeslot");
                row[3] = rs.getString("first_name");
                row[4] = rs.getString("last_name");
                row[5] = rs.getString("middle");
                row[6] = rs.getString("contact");
                row[7] = rs.getString("service_name");

                model.addRow(row);

            }

            rs.close();
            pst.close();
            con.close();
            
            // Hide first column (finished_id)
            oncomingTable.getColumnModel().getColumn(0).setMinWidth(0);
            oncomingTable.getColumnModel().getColumn(0).setMaxWidth(0);
            oncomingTable.getColumnModel().getColumn(0).setWidth(0);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading appointments: " + e.getMessage());
        }
    }

    
    private void addRightClickMenuToOncomingTable() {
        // Create popup menu
        JPopupMenu popupMenu = new JPopupMenu();
        JMenuItem finishItem = new JMenuItem("Appointment Details");
        popupMenu.add(finishItem);

        // Attach popup menu to the table
        oncomingTable.setComponentPopupMenu(popupMenu);

        // Add mouse listener to detect which row is clicked
        oncomingTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent evt) {
                showPopup(evt);
            }

            @Override
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                showPopup(evt);
            }

            private void showPopup(java.awt.event.MouseEvent evt) {
                if (evt.isPopupTrigger()) {
                    int row = oncomingTable.rowAtPoint(evt.getPoint());
                    oncomingTable.setRowSelectionInterval(row, row);
                }
            }
        });

    // Add action when "Finish Appointment" is clicked
    finishItem.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = oncomingTable.getSelectedRow();
            if (selectedRow != -1) {
                // Get selected row data
                Object date = oncomingTable.getValueAt(selectedRow, 0);
                Object time = oncomingTable.getValueAt(selectedRow, 1);
                Object firstName = oncomingTable.getValueAt(selectedRow, 2);
                Object lastName = oncomingTable.getValueAt(selectedRow, 3);
                Object service = oncomingTable.getValueAt(selectedRow, 6);

                // Open Finish Appointment form and pass data
                int appointmentId = (int) oncomingTable.getValueAt(selectedRow, 0); // now column 0 is ID
                B5_FinishApt finishForm = new B5_FinishApt(appointmentId);
                finishForm.setVisible(true);

            } else {
                JOptionPane.showMessageDialog(null, "Please select an appointment first.");
            }
        }
    });
}

    

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new B1_AdminHome().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNLogout;
    private javax.swing.JButton BTNaddappointment;
    private javax.swing.JButton BTNadduser;
    private javax.swing.JButton BTNfinishedapts;
    private javax.swing.JButton BTNhome;
    private javax.swing.JButton BTNviewarchive;
    private javax.swing.JTable TABLEdentistaccounts;
    private javax.swing.JLabel TXTdentistaccounts;
    private javax.swing.JLabel TXTdentistaccounts1;
    private javax.swing.JButton ViewUserAccounts;
    private javax.swing.JScrollPane dentistAccs;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JTable oncomingTable;
    private javax.swing.JLabel sideLogo;
    // End of variables declaration//GEN-END:variables
}
