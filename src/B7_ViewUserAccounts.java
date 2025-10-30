import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class B7_ViewUserAccounts extends javax.swing.JFrame {

    /**
     * Creates new form B7_ViewUserAccounts
     */
    public B7_ViewUserAccounts() {
        setContentPane(new backgroundPanel("/images/backgroundImage.png"));
        initComponents();
        setLocationRelativeTo(null);
        loadUsers();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        TXTdentistaccounts = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        BTNarchive = new javax.swing.JButton();
        dentistAccs = new javax.swing.JScrollPane();
        TABLEdentistaccounts = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        BTNLogout = new javax.swing.JButton();
        BTNadduser = new javax.swing.JButton();
        BTNviewarchive = new javax.swing.JButton();
        jSeparator8 = new javax.swing.JSeparator();
        jSeparator9 = new javax.swing.JSeparator();
        BTNaddappointment = new javax.swing.JButton();
        sideLogo = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        BTNfinishedapts = new javax.swing.JButton();
        BTNhome = new javax.swing.JButton();
        ViewUserAccounts = new javax.swing.JButton();
        BTNupdate = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        TXTdentistaccounts.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        TXTdentistaccounts.setText("Secretary Accounts:");

        BTNarchive.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNarchive.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/AdminArchive.png"))); // NOI18N
        BTNarchive.setText("Archive");
        BTNarchive.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNarchiveActionPerformed(evt);
            }
        });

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

        jPanel6.setBackground(new java.awt.Color(0, 102, 102));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 8, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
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

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("DENTAL CLINIC");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("TOOTHSTATION");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(204, 204, 204));
        jLabel10.setText("ADMIN");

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
                .addComponent(jLabel10)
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
                .addComponent(jSeparator8)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(sideLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel13)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(BTNhome, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))))
                .addContainerGap(15, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSeparator9)
                .addContainerGap())
            .addComponent(ViewUserAccounts, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sideLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BTNhome, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jSeparator8, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addComponent(BTNadduser, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ViewUserAccounts, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BTNviewarchive, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jSeparator9, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BTNaddappointment, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BTNfinishedapts, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BTNLogout)
                .addGap(14, 14, 14))
        );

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
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(TXTdentistaccounts)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 295, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BTNupdate, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BTNarchive, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(dentistAccs, javax.swing.GroupLayout.PREFERRED_SIZE, 720, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(BTNarchive, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(BTNupdate, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(TXTdentistaccounts)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(dentistAccs, javax.swing.GroupLayout.PREFERRED_SIZE, 383, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41))
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BTNarchiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNarchiveActionPerformed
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
    }//GEN-LAST:event_BTNarchiveActionPerformed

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
    }//GEN-LAST:event_BTNupdateActionPerformed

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
            JOptionPane.showMessageDialog(null, "Error loading user accounts: " + e.getMessage());
        }
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new B7_ViewUserAccounts().setVisible(true);
            }
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNLogout;
    private javax.swing.JButton BTNaddappointment;
    private javax.swing.JButton BTNadduser;
    private javax.swing.JButton BTNarchive;
    private javax.swing.JButton BTNfinishedapts;
    private javax.swing.JButton BTNhome;
    private javax.swing.JButton BTNupdate;
    private javax.swing.JButton BTNviewarchive;
    private javax.swing.JTable TABLEdentistaccounts;
    private javax.swing.JLabel TXTdentistaccounts;
    private javax.swing.JButton ViewUserAccounts;
    private javax.swing.JScrollPane dentistAccs;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JSeparator jSeparator9;
    private javax.swing.JLabel sideLogo;
    // End of variables declaration//GEN-END:variables
}
