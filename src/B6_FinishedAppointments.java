import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.Image;
import java.awt.Color;
import java.util.Date;  // for JDateChooser
import java.time.*;    // for LocalDate, LocalTime, ZoneId
import java.time.format.DateTimeFormatter; // for formatting times
import java.util.HashSet;
import java.util.Set;
import javax.swing.DefaultListCellRenderer; // for custom JList rendering
import com.toedter.calendar.JDateChooser;
import java.sql.SQLException;





public class B6_FinishedAppointments extends javax.swing.JFrame {

    private JList<String> LISTtimeslots;
    private Set<String> takenSlots = new HashSet<>();
    
    public B6_FinishedAppointments() {
        setContentPane(new backgroundPanel("/images/backgroundImage.png"));
    initComponents();
    setLocationRelativeTo(null);
    
    LISTtimeslots = new JList<>(); // ✅ Initialize here


    loadFinishedAppointments();
    loadOncomingAppointments();
    loadCancelledAppointments();
    updateAvailableTimeSlots(new Date()); // optional
    addSearchFilter();

    // Clear selections when switching tables
        oncomingTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent evt) {
                finishedTable.clearSelection();
            }
        });

        finishedTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent evt) {
                oncomingTable.clearSelection();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        FLDfinishedsearchbar = new javax.swing.JTextField();
        FinishedAppointments = new javax.swing.JTabbedPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        oncomingTable = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        finishedTable = new javax.swing.JTable();
        jScrollPane = new javax.swing.JScrollPane();
        cancelledTable = new javax.swing.JTable();
        BTNFinishApt = new javax.swing.JButton();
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
        BTNreschedule = new javax.swing.JButton();
        BTNcancel = new javax.swing.JButton();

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

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel4.setText("Appointments");

        FLDfinishedsearchbar.setText("Search ");
        FLDfinishedsearchbar.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                FLDfinishedsearchbarFocusGained(evt);
            }
        });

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
                "Apt_ID", "First Name", "Last Name", "M.I.", "Date", "Time", "Contact", "Service"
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

        FinishedAppointments.addTab("Oncoming Appointments", jScrollPane2);

        finishedTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Apt_ID", "First Name", "Last Name", "M.I.", "Date", "Time", "Contact", "Service", "Cost"
            }
        ));
        jScrollPane3.setViewportView(finishedTable);

        FinishedAppointments.addTab("Finished Appointments", jScrollPane3);

        cancelledTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Cancelled_id", "Apt_ID", "First Name", "Last Name", "M.I.", "Date", "Time", "Contact", "Service"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane.setViewportView(cancelledTable);

        FinishedAppointments.addTab("Cancelled Appointments", jScrollPane);

        BTNFinishApt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNFinishApt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/sidepanellogo (12) (1).png"))); // NOI18N
        BTNFinishApt.setText("Finish Appointment");
        BTNFinishApt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNFinishAptActionPerformed(evt);
            }
        });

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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

        BTNreschedule.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNreschedule.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/sidepanellogo (12) (1).png"))); // NOI18N
        BTNreschedule.setText("Reschedule");
        BTNreschedule.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNrescheduleActionPerformed(evt);
            }
        });

        BTNcancel.setBackground(new java.awt.Color(153, 0, 51));
        BTNcancel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNcancel.setForeground(new java.awt.Color(255, 255, 255));
        BTNcancel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/sidepanellogo (12) (1).png"))); // NOI18N
        BTNcancel.setText("Cancel");
        BTNcancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNcancelActionPerformed(evt);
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(6, 6, 6)
                            .addComponent(jLabel4)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 538, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(FinishedAppointments, javax.swing.GroupLayout.PREFERRED_SIZE, 719, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(BTNFinishApt, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BTNreschedule)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BTNcancel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(FLDfinishedsearchbar, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(26, 26, 26)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4)))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(FLDfinishedsearchbar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BTNFinishApt)
                    .addComponent(BTNreschedule)
                    .addComponent(BTNcancel))
                .addGap(18, 18, 18)
                .addComponent(FinishedAppointments, javax.swing.GroupLayout.PREFERRED_SIZE, 376, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(45, Short.MAX_VALUE))
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void FLDfinishedsearchbarFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_FLDfinishedsearchbarFocusGained
        FLDfinishedsearchbar.setText("");
    }//GEN-LAST:event_FLDfinishedsearchbarFocusGained

    private void BTNFinishAptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNFinishAptActionPerformed
        int selectedFinishedRow = finishedTable.getSelectedRow();
        int selectedOncomingRow = oncomingTable.getSelectedRow();

        // Check if the user selected a row from finishedTable
        if (selectedFinishedRow != -1) {
            JOptionPane.showMessageDialog(null, "Appointment already finished.");
            return;
        }

        // Check if the user selected a row from oncomingTable
        if (selectedOncomingRow != -1) {
            int appointmentId = (int) oncomingTable.getValueAt(selectedOncomingRow, 0);

            // Open Finish Appointment form and pass the ID
            C4_FinishApt finishForm = new C4_FinishApt(appointmentId);
            finishForm.setLocationRelativeTo(null); // center window
            finishForm.setVisible(true);
            dispose();
        } 
        else {
            JOptionPane.showMessageDialog(null, "Please select an appointment first.");
        }
    }//GEN-LAST:event_BTNFinishAptActionPerformed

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

    private void BTNrescheduleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNrescheduleActionPerformed
        int selectedRow = oncomingTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an appointment to reschedule.");
            return;
        }

        int appointmentId = (int) oncomingTable.getValueAt(selectedRow, 0);

        // Create JDateChooser for date
        JDateChooser calendar = new JDateChooser();
        calendar.setDateFormatString("yyyy-MM-dd");

        // Create JList for timeslots
        LISTtimeslots = new JList<>();
        LISTtimeslots.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Function to refresh available timeslots
        Runnable refreshSlots = () -> {
            Date selectedDate = calendar.getDate();
            if (selectedDate == null) return;

            try (Connection conn = DatabaseConnection.getConnection()) {
                java.sql.Date sqlDate = new java.sql.Date(selectedDate.getTime());
                String sql = "SELECT timeslot FROM appointments WHERE apt_date = ?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setDate(1, sqlDate);
                ResultSet rs = pst.executeQuery();

                takenSlots.clear();
                while (rs.next()) {
                    takenSlots.add(rs.getString("timeslot"));
                }

                rs.close();
                pst.close();

                String[] allSlots = {"09:00 AM", "10:00 AM", "11:00 AM", "01:00 PM",
                                     "02:00 PM", "03:00 PM", "04:00 PM", "05:00 PM"};

                LocalDate today = LocalDate.now();
                LocalTime now = LocalTime.now();
                LocalDate selected = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

                DefaultListCellRenderer renderer = new DefaultListCellRenderer() {
                    @Override
                    public java.awt.Component getListCellRendererComponent(JList<?> list, Object value, int index,
                            boolean isSelected, boolean cellHasFocus) {
                        java.awt.Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                        String slot = value.toString();
                        boolean isTaken = takenSlots.contains(slot);
                        boolean isPastTime = false;
                        boolean isPastDate = selected.isBefore(today);

                        if (!isPastDate && selected.equals(today)) {
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
                            LocalTime slotTime = LocalTime.parse(slot, formatter);
                            if (slotTime.isBefore(now)) isPastTime = true;
                        }

                        if (isTaken || isPastTime || isPastDate) {
                            c.setForeground(Color.GRAY);
                        } else {
                            c.setForeground(Color.BLACK);
                        }
                        return c;
                    }
                };

                LISTtimeslots.setListData(allSlots);
                LISTtimeslots.setCellRenderer(renderer);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error loading timeslots: " + e.getMessage());
            }
        };

        // Initial load
        refreshSlots.run();

        // Refresh when date changes
        calendar.addPropertyChangeListener("date", evt2 -> refreshSlots.run());

        // JOptionPane
        Object[] form = {"Select new date:", calendar, "Select new timeslot:", new JScrollPane(LISTtimeslots)};
        int result = JOptionPane.showConfirmDialog(this, form, "Reschedule Appointment", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            String newTime = LISTtimeslots.getSelectedValue();
            Date newDateObj = calendar.getDate();

            if (newTime == null) {
                JOptionPane.showMessageDialog(this, "Please select a valid timeslot.");
                return;
            }
            if (newDateObj == null) {
                JOptionPane.showMessageDialog(this, "Please select a valid date.");
                return;
            }

            try (Connection con = DatabaseConnection.getConnection()) {
                String sql = "UPDATE appointments SET apt_date = ?, timeslot = ? WHERE appointment_id = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setDate(1, new java.sql.Date(newDateObj.getTime()));
                pst.setString(2, newTime);
                pst.setInt(3, appointmentId);
                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Appointment rescheduled successfully.");
                loadOncomingAppointments(); // Refresh table
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error rescheduling appointment: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_BTNrescheduleActionPerformed

    private void BTNcancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNcancelActionPerformed
        int selectedRow = oncomingTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an appointment to cancel.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to cancel this appointment?", 
                "Confirm Cancellation", 
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try (Connection con = DatabaseConnection.getConnection()) {
            int appointmentId = (int) oncomingTable.getValueAt(selectedRow, 0);

            // 🟢 Insert to cancelled_appointments
            String insertSQL = """
                INSERT INTO cancelled_appointments 
                (appointment_id, patient_id, history_id, service_id, timeslot, apt_date, reason, cancelled_date)
                SELECT appointment_id, patient_id, history_id, service_id, timeslot, apt_date, ?, NOW()
                FROM appointments
                WHERE appointment_id = ?
            """;

            PreparedStatement psInsert = con.prepareStatement(insertSQL);
            psInsert.setString(1, "Cancelled by patient");
            psInsert.setInt(2, appointmentId);
            int rowsInserted = psInsert.executeUpdate();

            if (rowsInserted > 0) {
                // 🗑️ Delete from appointments
                String deleteSQL = "DELETE FROM appointments WHERE appointment_id = ?";
                PreparedStatement psDelete = con.prepareStatement(deleteSQL);
                psDelete.setInt(1, appointmentId);
                psDelete.executeUpdate();

                // 🔄 Auto-refresh all tables
                loadOncomingAppointments();
                loadFinishedAppointments();
                loadCancelledAppointments();

                JOptionPane.showMessageDialog(this, "Appointment successfully moved to Cancelled Appointments.");
            } else {
                JOptionPane.showMessageDialog(this, "No matching appointment found to cancel.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error cancelling appointment: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_BTNcancelActionPerformed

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
                row[1] = rs.getString("first_name");
                row[2] = rs.getString("last_name");
                row[3] = rs.getString("middle");
                row[4] = rs.getDate("apt_date");
                row[5] = rs.getString("timeslot");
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
                row[1] = rs.getString("first_name");
                row[2] = rs.getString("last_name");
                row[3] = rs.getString("middle");
                row[4] = rs.getDate("date");
                row[5] = rs.getString("time");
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
    private void loadCancelledAppointments() {
        // Make sure cancelledTable is a JTable
        DefaultTableModel model = (DefaultTableModel) cancelledTable.getModel();
        model.setRowCount(0); // Clear existing rows

        try (Connection con = DatabaseConnection.getConnection()) {

            String sql = "SELECT ca.cancelled_id, ca.appointment_id, ca.apt_date, ca.timeslot, " +
                         "p.first_name, p.last_name, p.middle, p.contact, s.service_name, ca.cancelled_date " +
                         "FROM cancelled_appointments ca " +
                         "JOIN patients p ON ca.patient_id = p.patient_id " +
                         "JOIN services s ON ca.service_id = s.service_id " +
                         "ORDER BY ca.cancelled_date DESC";

            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Object[] row = new Object[10];
                row[0] = rs.getInt("cancelled_id");
                row[1] = rs.getInt("appointment_id");
                row[2] = rs.getString("first_name");
                row[3] = rs.getString("middle");
                row[4] = rs.getString("last_name");
                row[5] = rs.getDate("apt_date");
                row[6] = rs.getString("timeslot");
                row[7] = rs.getString("contact");
                row[8] = rs.getString("service_name");
                row[9] = rs.getDate("cancelled_date");

                model.addRow(row);
            }

            rs.close();
            pst.close();

            // Hide first column (cancelled_id)
            cancelledTable.getColumnModel().getColumn(0).setMinWidth(0);
            cancelledTable.getColumnModel().getColumn(0).setMaxWidth(0);
            cancelledTable.getColumnModel().getColumn(0).setWidth(0);
            // Hide second column (cancelled_id)
            cancelledTable.getColumnModel().getColumn(1).setMinWidth(0);
            cancelledTable.getColumnModel().getColumn(1).setMaxWidth(0);
            cancelledTable.getColumnModel().getColumn(1).setWidth(0);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading cancelled appointments: " + e.getMessage());
        }
    }


    
    private void addSearchFilter() {
        // Set up sorters for both tables
        DefaultTableModel oncomingModel = (DefaultTableModel) oncomingTable.getModel();
        DefaultTableModel finishedModel = (DefaultTableModel) finishedTable.getModel();

        TableRowSorter<DefaultTableModel> oncomingSorter = new TableRowSorter<>(oncomingModel);
        TableRowSorter<DefaultTableModel> finishedSorter = new TableRowSorter<>(finishedModel);

        oncomingTable.setRowSorter(oncomingSorter);
        finishedTable.setRowSorter(finishedSorter);

        // Add DocumentListener to the search bar
        FLDfinishedsearchbar.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }

            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }

            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }

            private void filter() {
                String text = FLDfinishedsearchbar.getText();
                if (text.trim().length() == 0) {
                    oncomingSorter.setRowFilter(null);
                    finishedSorter.setRowFilter(null);
                } else {
                    RowFilter<DefaultTableModel, Object> rf = RowFilter.regexFilter("(?i)" + text);
                    oncomingSorter.setRowFilter(rf);
                    finishedSorter.setRowFilter(rf);
                }
            }
        });
    }
    private void updateAvailableTimeSlots(Date selectedDate) {
    if (selectedDate == null) return;

    try (Connection conn = DatabaseConnection.getConnection()) {
        java.sql.Date sqlDate = new java.sql.Date(selectedDate.getTime());

        // Get taken timeslots
        String sql = "SELECT timeslot FROM appointments WHERE apt_date = ?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setDate(1, sqlDate);
        ResultSet rs = pst.executeQuery();

        takenSlots.clear();
        while (rs.next()) {
            takenSlots.add(rs.getString("timeslot"));
        }

        rs.close();
        pst.close();

        // All possible timeslots (9AM-11AM, 1PM-5PM)
        String[] allSlots = {"09:00 AM", "10:00 AM", "11:00 AM", "01:00 PM", "02:00 PM", "03:00 PM", "04:00 PM", "05:00 PM"};

        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        LocalDate selected = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        // Gray out unavailable times
        DefaultListCellRenderer renderer = new DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                java.awt.Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                String slot = value.toString();
                boolean isTaken = takenSlots.contains(slot);
                boolean isPastTime = false;
                boolean isPastDate = selected.isBefore(today);

                if (!isPastDate && selected.equals(today)) {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
                    LocalTime slotTime = LocalTime.parse(slot, formatter);
                    if (slotTime.isBefore(now)) isPastTime = true;
                }

                if (isTaken || isPastTime || isPastDate) {
                    c.setForeground(Color.GRAY);
                } else {
                    c.setForeground(Color.BLACK);
                }
                return c;
            }
        };

        LISTtimeslots.setListData(allSlots);
        LISTtimeslots.setCellRenderer(renderer);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading available timeslots: " + e.getMessage());
    }
}

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new B6_FinishedAppointments().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNFinishApt;
    private javax.swing.JButton BTNLogout;
    private javax.swing.JButton BTNaddappointment;
    private javax.swing.JButton BTNadduser;
    private javax.swing.JButton BTNcancel;
    private javax.swing.JButton BTNfinishedapts;
    private javax.swing.JButton BTNhome;
    private javax.swing.JButton BTNreschedule;
    private javax.swing.JButton BTNviewarchive;
    private javax.swing.JTextField FLDfinishedsearchbar;
    private javax.swing.JTabbedPane FinishedAppointments;
    private javax.swing.JButton ViewUserAccounts;
    private javax.swing.JTable cancelledTable;
    private javax.swing.JTable finishedTable;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JSeparator jSeparator9;
    private javax.swing.JTable oncomingTable;
    private javax.swing.JLabel sideLogo;
    // End of variables declaration//GEN-END:variables
}
