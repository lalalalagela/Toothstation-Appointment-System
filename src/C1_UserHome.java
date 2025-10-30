import java.sql.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import javax.swing.*;
import java.awt.Image;



public class C1_UserHome extends javax.swing.JFrame {
    
    public C1_UserHome() {
        setContentPane(new backgroundPanel("/images/backgroundImage.png"));
        initComponents();
        setLocationRelativeTo(null);
        loadOncomingAppointments();
        addRightClickMenuToOncomingTable();
        loadFinishedAppointments();
        updateAppointmentCounts();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jPanel10 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        BTNLogout = new javax.swing.JButton();
        logo = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        AptCountToday = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        TotalMonthlyAppointments = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        FinishedAptCountToday = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        BTNaddappointment = new javax.swing.JButton();
        BTNaddappointment1 = new javax.swing.JButton();
        FinishedAppointments = new javax.swing.JTabbedPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        oncomingTable = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        finishedTable = new javax.swing.JTable();

        jButton1.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel10.setBackground(new java.awt.Color(0, 102, 102));

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 8, Short.MAX_VALUE)
        );

        jPanel1.setBackground(new java.awt.Color(0, 102, 102));

        BTNLogout.setBackground(new java.awt.Color(232, 232, 232));
        BTNLogout.setFont(new java.awt.Font("Franklin Gothic Medium Cond", 0, 16)); // NOI18N
        BTNLogout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/logoutUser.png"))); // NOI18N
        BTNLogout.setText("Logout");
        BTNLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNLogoutActionPerformed(evt);
            }
        });

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sidepanellogo.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("TOOTHSTATION DENTAL CLINIC");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(logo)
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(BTNLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BTNLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel1.setText("Dashboard");

        jPanel3.setBackground(new java.awt.Color(204, 204, 204));

        jPanel4.setBackground(new java.awt.Color(255, 204, 153));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Remaining Appointments");

        AptCountToday.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        AptCountToday.setText("0");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Today");

        jPanel7.setBackground(new java.awt.Color(255, 153, 102));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 18, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(58, 58, 58)
                                .addComponent(jLabel5))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(90, 90, 90)
                        .addComponent(AptCountToday)))
                .addGap(18, 18, 18))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap(8, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(AptCountToday)
                .addContainerGap())
            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel6.setBackground(new java.awt.Color(204, 204, 255));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Total Apointments for this");

        TotalMonthlyAppointments.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        TotalMonthlyAppointments.setText("0");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("Month:");

        jPanel14.setBackground(new java.awt.Color(102, 102, 255));

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 18, Short.MAX_VALUE)
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(68, 68, 68)
                        .addComponent(jLabel7))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(jLabel4))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(89, 89, 89)
                        .addComponent(TotalMonthlyAppointments)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TotalMonthlyAppointments)
                .addContainerGap(12, Short.MAX_VALUE))
            .addComponent(jPanel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel5.setBackground(new java.awt.Color(187, 225, 187));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Finished Appointments");

        FinishedAptCountToday.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        FinishedAptCountToday.setText("0");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Today");

        jPanel13.setBackground(new java.awt.Color(102, 153, 0));

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 18, Short.MAX_VALUE)
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(49, 49, 49)
                                .addComponent(jLabel6)))
                        .addGap(25, 25, 25))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(93, 93, 93)
                        .addComponent(FinishedAptCountToday)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FinishedAptCountToday)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        BTNaddappointment.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNaddappointment.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/sidepanellogo (10) (1).png"))); // NOI18N
        BTNaddappointment.setText(" Add New Appointment");
        BTNaddappointment.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        BTNaddappointment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNaddappointmentActionPerformed(evt);
            }
        });

        BTNaddappointment1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNaddappointment1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/sidepanellogo (11) (1).png"))); // NOI18N
        BTNaddappointment1.setText("View Appointments");
        BTNaddappointment1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        BTNaddappointment1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNaddappointment1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BTNaddappointment1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BTNaddappointment, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(BTNaddappointment)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BTNaddappointment1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        FinishedAppointments.setBackground(new java.awt.Color(204, 204, 204));
        FinishedAppointments.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 51, 51)));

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
        if (oncomingTable.getColumnModel().getColumnCount() > 0) {
            oncomingTable.getColumnModel().getColumn(0).setPreferredWidth(40);
            oncomingTable.getColumnModel().getColumn(1).setPreferredWidth(90);
            oncomingTable.getColumnModel().getColumn(2).setPreferredWidth(80);
            oncomingTable.getColumnModel().getColumn(3).setPreferredWidth(100);
            oncomingTable.getColumnModel().getColumn(4).setPreferredWidth(100);
            oncomingTable.getColumnModel().getColumn(5).setPreferredWidth(40);
            oncomingTable.getColumnModel().getColumn(6).setPreferredWidth(120);
            oncomingTable.getColumnModel().getColumn(7).setPreferredWidth(150);
        }

        FinishedAppointments.addTab("Oncoming Appointments", jScrollPane2);

        finishedTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Apt_ID", "Date", "Time", "First Name", "Last Name", "M.I.", "Contact", "Service", "Cost"
            }
        ));
        jScrollPane3.setViewportView(finishedTable);
        if (finishedTable.getColumnModel().getColumnCount() > 0) {
            finishedTable.getColumnModel().getColumn(0).setPreferredWidth(40);
            finishedTable.getColumnModel().getColumn(1).setPreferredWidth(90);
            finishedTable.getColumnModel().getColumn(2).setPreferredWidth(80);
            finishedTable.getColumnModel().getColumn(3).setPreferredWidth(100);
            finishedTable.getColumnModel().getColumn(4).setPreferredWidth(100);
            finishedTable.getColumnModel().getColumn(5).setPreferredWidth(40);
            finishedTable.getColumnModel().getColumn(6).setPreferredWidth(100);
            finishedTable.getColumnModel().getColumn(7).setPreferredWidth(120);
            finishedTable.getColumnModel().getColumn(8).setPreferredWidth(100);
        }

        FinishedAppointments.addTab("Finished Appointments", jScrollPane3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 590, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(FinishedAppointments, javax.swing.GroupLayout.PREFERRED_SIZE, 707, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(13, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(FinishedAppointments, javax.swing.GroupLayout.PREFERRED_SIZE, 395, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BTNLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNLogoutActionPerformed
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Confirm Logout", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            new A_LoginPage().setVisible(true); 
            dispose();}
    }//GEN-LAST:event_BTNLogoutActionPerformed

    private void BTNaddappointmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNaddappointmentActionPerformed
        C2_AddAppointment addAptForm = new C2_AddAppointment();
        addAptForm.setVisible(true);
        dispose();
    }//GEN-LAST:event_BTNaddappointmentActionPerformed

    private void BTNaddappointment1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNaddappointment1ActionPerformed
        C5_FinishedAppointments finishedapts = new C5_FinishedAppointments();
        finishedapts.show();
        dispose();
    }//GEN-LAST:event_BTNaddappointment1ActionPerformed
    
    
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
                C4_FinishApt finishForm = new C4_FinishApt(appointmentId);
                finishForm.setVisible(true);
                dispose();

            } else {
                JOptionPane.showMessageDialog(null, "Please select an appointment first.");
            }
        }
    });
}

    private void loadFinishedAppointments() {
        DefaultTableModel model = (DefaultTableModel) finishedTable.getModel();
        model.setRowCount(0); // Clear existing rows

        try {
            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT fa.finished_id, fa.date, fa.time, " +
                         "p.first_name, p.last_name, p.middle, p.contact, s.service_name, fa.cost " +
                         "FROM finished_appointments fa " +
                         "JOIN patients p ON fa.patient_id = p.patient_id " +
                         "JOIN services s ON fa.service_id = s.service_id " +
                         "ORDER BY fa.date DESC, fa.time DESC";

            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Object[] row = new Object[9];
                row[0] = rs.getInt("finished_id");
                row[1] = rs.getDate("date");
                row[2] = rs.getString("time");
                row[3] = rs.getString("first_name");
                row[4] = rs.getString("last_name");
                row[5] = rs.getString("middle");
                row[6] = rs.getString("contact");
                row[7] = rs.getString("service_name");
                row[8] = rs.getBigDecimal("cost");
                model.addRow(row);
            }

            rs.close();
            pst.close();
            con.close();
            
            // Hide first column (finished_id)
            finishedTable.getColumnModel().getColumn(0).setMinWidth(0);
            finishedTable.getColumnModel().getColumn(0).setMaxWidth(0);
            finishedTable.getColumnModel().getColumn(0).setWidth(0);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading finished appointments: " + e.getMessage());
        }
    }
    
    private void updateAppointmentCounts() {
        int todayAppointments = 0;
        int todayFinished = 0;
        int monthlyAppointments = 0;

        String sqlToday = "SELECT COUNT(*) AS count FROM appointments WHERE DATE(apt_date) = CURDATE()";
        String sqlFinished = "SELECT COUNT(*) AS count FROM finished_appointments WHERE DATE(date) = CURDATE()";
        String sqlMonthly = "SELECT COUNT(*) AS count FROM appointments WHERE MONTH(apt_date) = MONTH(CURDATE()) AND YEAR(apt_date) = YEAR(CURDATE())";

        try (Connection con = DatabaseConnection.getConnection()) {
            // --- Count today's scheduled appointments ---
            try (PreparedStatement pst = con.prepareStatement(sqlToday);
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) todayAppointments = rs.getInt("count");
            }

            // --- Count today's finished appointments ---
            try (PreparedStatement pst = con.prepareStatement(sqlFinished);
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) todayFinished = rs.getInt("count");
            }

            // --- Count total monthly appointments ---
            try (PreparedStatement pst = con.prepareStatement(sqlMonthly);
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) monthlyAppointments = rs.getInt("count");
            }

            // --- Update the labels in your GUI ---
            AptCountToday.setText(String.valueOf(todayAppointments));
            FinishedAptCountToday.setText(String.valueOf(todayFinished));
            TotalMonthlyAppointments.setText(String.valueOf(monthlyAppointments));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error counting appointments: " + e.getMessage());
        }
    }




    
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new C1_UserHome().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AptCountToday;
    private javax.swing.JButton BTNLogout;
    private javax.swing.JButton BTNaddappointment;
    private javax.swing.JButton BTNaddappointment1;
    private javax.swing.JTabbedPane FinishedAppointments;
    private javax.swing.JLabel FinishedAptCountToday;
    private javax.swing.JLabel TotalMonthlyAppointments;
    private javax.swing.JTable finishedTable;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel logo;
    private javax.swing.JTable oncomingTable;
    // End of variables declaration//GEN-END:variables
}
