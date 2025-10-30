import java.sql.*;
import javax.swing.*;



public class B3_ViewArchivedUser extends javax.swing.JFrame {

    public B3_ViewArchivedUser() {
        setContentPane(new backgroundPanel("/images/backgroundImage.png"));
        initComponents();
        setLocationRelativeTo(null);
        loadArchivedUsers();
        addRightClickMenu();
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        TXTdentistaccounts = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        BTNreactivate = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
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
        dentistAccs = new javax.swing.JScrollPane();
        TABLEdentistaccounts = new javax.swing.JTable();
        BTNupdate = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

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

        TXTdentistaccounts.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        TXTdentistaccounts.setText("Archived Users:");

        BTNreactivate.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNreactivate.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/reactivate (1) (1).png"))); // NOI18N
        BTNreactivate.setText("Reactivate");
        BTNreactivate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNreactivateActionPerformed(evt);
            }
        });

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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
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

        BTNupdate.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNupdate.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/Update.png"))); // NOI18N
        BTNupdate.setText("Update");
        BTNupdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNupdateActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(TXTdentistaccounts)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 421, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(BTNreactivate))
                    .addComponent(dentistAccs, javax.swing.GroupLayout.PREFERRED_SIZE, 721, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(442, 442, 442)
                    .addComponent(BTNupdate, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(442, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(BTNreactivate, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(TXTdentistaccounts)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(dentistAccs, javax.swing.GroupLayout.PREFERRED_SIZE, 383, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(42, 42, 42))))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(249, 249, 249)
                    .addComponent(BTNupdate, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(250, Short.MAX_VALUE)))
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

    private void ViewUserAccountsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewUserAccountsActionPerformed
        B7_ViewUserAccounts userAccounts = new B7_ViewUserAccounts();
        userAccounts.show();
        dispose();
    }//GEN-LAST:event_ViewUserAccountsActionPerformed

    private void jPanel1HierarchyChanged(java.awt.event.HierarchyEvent evt) {//GEN-FIRST:event_jPanel1HierarchyChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanel1HierarchyChanged

    private void BTNupdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNupdateActionPerformed
        int row = TABLEdentistaccounts.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Please select a user to update.");
            return;
        }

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
                PreparedStatement ps;

                if (passwordField.getPassword().length == 0) {
                    // No password change
                    sql = "UPDATE secretary_accounts SET first_name=?, middle_name=?, last_name=? WHERE username=?";
                    ps = conn.prepareStatement(sql);
                    ps.setString(1, fNameField.getText().trim());
                    ps.setString(2, mNameField.getText().trim());
                    ps.setString(3, lNameField.getText().trim());
                    ps.setString(4, username);
                } else {
                    // With password change
                    sql = "UPDATE secretary_accounts SET first_name=?, middle_name=?, last_name=?, password=? WHERE username=?";
                    ps = conn.prepareStatement(sql);
                    ps.setString(1, fNameField.getText().trim());
                    ps.setString(2, mNameField.getText().trim());
                    ps.setString(3, lNameField.getText().trim());
                    ps.setString(4, new String(passwordField.getPassword()));
                    ps.setString(5, username);
                }

                int updated = ps.executeUpdate();
                if (updated > 0) {
                    JOptionPane.showMessageDialog(null, "User updated successfully!");
                    loadArchivedUsers(); // refresh table
                } else {
                    JOptionPane.showMessageDialog(null, "No changes were made.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error updating user: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }//GEN-LAST:event_BTNupdateActionPerformed

    private void BTNreactivateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNreactivateActionPerformed
        int row = TABLEdentistaccounts.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to reactivate.");
            return;
        }

        String username = TABLEdentistaccounts.getValueAt(row, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(this,
            "Reactivate user '" + username + "'?",
            "Confirm Reactivation",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "UPDATE secretary_accounts SET status='Active' WHERE username=?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, username);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "User reactivated successfully!");
                    loadArchivedUsers(); // refresh the table
                } else {
                    JOptionPane.showMessageDialog(this, "No user was updated. Please check the selected user.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error reactivating user: " + ex.getMessage());
            }
        }
    }//GEN-LAST:event_BTNreactivateActionPerformed

    private void loadArchivedUsers() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT username, first_name, last_name, middle_name, status FROM secretary_accounts WHERE status='Archived'";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) TABLEdentistaccounts.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("username"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("middle_name"),
                    rs.getString("status")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading archived users: " + e.getMessage());
        }
    }

    private void addRightClickMenu() {
        JPopupMenu popupMenu = new JPopupMenu();
        JMenuItem reactivateItem = new JMenuItem("Reactivate");
        popupMenu.add(reactivateItem);

        TABLEdentistaccounts.setComponentPopupMenu(popupMenu);

        TABLEdentistaccounts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent e) {
                int row = TABLEdentistaccounts.rowAtPoint(e.getPoint());
                if (row >= 0 && row < TABLEdentistaccounts.getRowCount()) {
                    TABLEdentistaccounts.setRowSelectionInterval(row, row);
                }
            }
        });

        reactivateItem.addActionListener(e -> {
            int row = TABLEdentistaccounts.getSelectedRow();
            if (row == -1) return;

            String username = TABLEdentistaccounts.getValueAt(row, 0).toString();

            int confirm = JOptionPane.showConfirmDialog(null,
                "Reactivate user '" + username + "'?", 
                "Confirm Reactivation", 
                JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                try (Connection conn = DatabaseConnection.getConnection()) {
                    String sql = "UPDATE secretary_accounts SET status='Active' WHERE username=?";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, username);
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(null, "User reactivated successfully!");
                    loadArchivedUsers(); // refresh table
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error reactivating user: " + ex.getMessage());
                }
            }
        });
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new B3_ViewArchivedUser().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNLogout;
    private javax.swing.JButton BTNaddappointment;
    private javax.swing.JButton BTNadduser;
    private javax.swing.JButton BTNfinishedapts;
    private javax.swing.JButton BTNhome;
    private javax.swing.JButton BTNreactivate;
    private javax.swing.JButton BTNupdate;
    private javax.swing.JButton BTNviewarchive;
    private javax.swing.JTable TABLEdentistaccounts;
    private javax.swing.JLabel TXTdentistaccounts;
    private javax.swing.JButton ViewUserAccounts;
    private javax.swing.JScrollPane dentistAccs;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JLabel sideLogo;
    // End of variables declaration//GEN-END:variables
}
