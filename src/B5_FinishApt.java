import javax.swing.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.awt.Image;


public class B5_FinishApt extends javax.swing.JFrame {

    private int appointmentId;
    
    public B5_FinishApt() {
        setContentPane(new backgroundPanel("/images/backgroundImage.png"));
        initComponents();
        setLocationRelativeTo(null);
        
    }
    public B5_FinishApt(int appointmentId) {
        initComponents();
        this.appointmentId = appointmentId;  // save it
        loadAppointmentDetails(appointmentId); // call method to fill labels
    }

    public void loadAppointmentDetails(int appointmentId) {
        try {
            Connection con = DatabaseConnection.getConnection();

            // --- Query for appointment, patient, and service details ---
            String sql = "SELECT p.patient_id, p.first_name, p.last_name, p.occupation, p.age, p.sex, p.status, " +
                         "p.address, p.contact, s.service_name, a.apt_date, a.timeslot " +
                         "FROM appointments a " +
                         "JOIN patients p ON a.patient_id = p.patient_id " +
                         "JOIN services s ON a.service_id = s.service_id " +
                         "WHERE a.appointment_id = ?";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, appointmentId);
            ResultSet rs = pst.executeQuery();

            int patientId = -1;

            if (rs.next()) {
                patientId = rs.getInt("patient_id");
                TXTpatientfullname.setText(rs.getString("first_name") + " " + rs.getString("last_name"));
                TXTpatientoccupation.setText(rs.getString("occupation"));
                TXTpatientage.setText(rs.getString("age"));
                TXTpatientsex.setText(rs.getString("sex"));
                TXTpatientstatus.setText(rs.getString("status"));
                TXTpatientAddress.setText(rs.getString("address"));
                TXTpatientcontnum.setText(rs.getString("contact"));
                TXTpatientservice.setText(rs.getString("service_name"));

                // ✅ Set appointment date and time
                TXTdate.setText(rs.getString("apt_date"));
                TXTtime.setText(rs.getString("timeslot"));
            } else {
                JOptionPane.showMessageDialog(this, "No data found for this appointment ID.");
            }

            rs.close();
            pst.close();

            // --- Load medical history if patient found ---
            if (patientId != -1) {
                String sql2 = "SELECT * FROM medical_history WHERE patient_id = ?";
                PreparedStatement pst2 = con.prepareStatement(sql2);
                pst2.setInt(1, patientId);
                ResultSet rs2 = pst2.executeQuery();

                if (rs2.next()) {
                    TXTdiabetes.setText(getStatus(rs2.getString("diabetes")));
                    TXTbleeding.setText(getStatus(rs2.getString("bleeding")));
                    TXTdrugsensitivity.setText(getStatus(rs2.getString("drug_sensitivity")));
                    TXTheartcondition.setText(getStatus(rs2.getString("heart_condition")));
                    TXThighbloodpressure.setText(getStatus(rs2.getString("high_blood")));
                    TXTrheumaticfever.setText(getStatus(rs2.getString("rheumatic_fever")));
                    TXTpregnant.setText(getStatus(rs2.getString("pregnant")));
                } else {
                    TXTdiabetes.setText("N/A");
                    TXTbleeding.setText("N/A");
                    TXTdrugsensitivity.setText("N/A");
                    TXTheartcondition.setText("N/A");
                    TXThighbloodpressure.setText("N/A");
                    TXTrheumaticfever.setText("N/A");
                    TXTpregnant.setText("N/A");
                }

                rs2.close();
                pst2.close();
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading patient details: " + e.getMessage());
        }
    }


// Helper method to convert DB value to "Positive" or "Negative"
private String getStatus(String value) {
    if (value == null) return "False";

    value = value.trim().toLowerCase();
    if (value.equals("1") || value.equals("yes") || value.equals("true") || value.equals("Yes")) {
        return "Yes";
    } else {
        return "No";
    }
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        Occupation = new javax.swing.JLabel();
        Status = new javax.swing.JLabel();
        Sex = new javax.swing.JLabel();
        Purpose = new javax.swing.JLabel();
        pname = new javax.swing.JLabel();
        Age = new javax.swing.JLabel();
        Address = new javax.swing.JLabel();
        Contact = new javax.swing.JLabel();
        jLabel62 = new javax.swing.JLabel();
        TXTpatientfullname = new javax.swing.JLabel();
        TXTpatientage = new javax.swing.JLabel();
        TXTpatientoccupation = new javax.swing.JLabel();
        TXTpatientsex = new javax.swing.JLabel();
        TXTpatientstatus = new javax.swing.JLabel();
        TXTpatientAddress = new javax.swing.JLabel();
        TXTpatientservice = new javax.swing.JLabel();
        TXTpatientcontnum = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        BTNfinishappointment = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        TXTdiabetes = new javax.swing.JLabel();
        TXTbleeding = new javax.swing.JLabel();
        TXTdrugsensitivity = new javax.swing.JLabel();
        TXTheartcondition = new javax.swing.JLabel();
        TXTrheumaticfever = new javax.swing.JLabel();
        TXTpregnant = new javax.swing.JLabel();
        TXThighbloodpressure = new javax.swing.JLabel();
        TXTdate = new javax.swing.JLabel();
        TXTtime = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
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

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(234, 234, 234));
        jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        Occupation.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Occupation.setText("Occupation: ");

        Status.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Status.setText("Status: ");

        Sex.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Sex.setText("Sex: ");

        Purpose.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Purpose.setText("Service");

        pname.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        pname.setText("Patient Name: ");

        Age.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Age.setText("Age: ");

        Address.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Address.setText("Address: ");

        Contact.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Contact.setText("Contact Number: ");

        jLabel62.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel62.setText("Patient Information");

        TXTpatientfullname.setText("[placeholder]");

        TXTpatientage.setText("[placeholder]");

        TXTpatientoccupation.setText("[placeholder]");

        TXTpatientsex.setText("[placeholder]");

        TXTpatientstatus.setText("[placeholder]");

        TXTpatientAddress.setText("[placeholder]");

        TXTpatientservice.setText("[placeholder]");

        TXTpatientcontnum.setText("[placeholder]");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel62)
                .addGap(82, 82, 82))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSeparator2)
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Address)
                    .addComponent(Age)
                    .addComponent(Purpose)
                    .addComponent(Sex)
                    .addComponent(Occupation)
                    .addComponent(Status)
                    .addComponent(Contact)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(pname)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TXTpatientfullname)
                    .addComponent(TXTpatientage)
                    .addComponent(TXTpatientsex)
                    .addComponent(TXTpatientoccupation)
                    .addComponent(TXTpatientstatus)
                    .addComponent(TXTpatientAddress)
                    .addComponent(TXTpatientcontnum)
                    .addComponent(TXTpatientservice))
                .addGap(73, 73, 73))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel62)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(TXTpatientfullname)
                        .addGap(15, 15, 15)
                        .addComponent(TXTpatientage)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(35, 35, 35)
                                .addComponent(TXTpatientoccupation))
                            .addComponent(TXTpatientsex))
                        .addGap(18, 18, 18)
                        .addComponent(TXTpatientstatus)
                        .addGap(18, 18, 18)
                        .addComponent(TXTpatientAddress)
                        .addGap(18, 18, 18)
                        .addComponent(TXTpatientcontnum)
                        .addGap(18, 18, 18)
                        .addComponent(TXTpatientservice))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(pname)
                        .addGap(15, 15, 15)
                        .addComponent(Age)
                        .addGap(18, 18, 18)
                        .addComponent(Sex)
                        .addGap(19, 19, 19)
                        .addComponent(Occupation)
                        .addGap(18, 18, 18)
                        .addComponent(Status)
                        .addGap(18, 18, 18)
                        .addComponent(Address)
                        .addGap(18, 18, 18)
                        .addComponent(Contact)
                        .addGap(18, 18, 18)
                        .addComponent(Purpose)))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        BTNfinishappointment.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/Submit.png"))); // NOI18N
        BTNfinishappointment.setText("Finish Appointment");
        BTNfinishappointment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNfinishappointmentActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(235, 235, 235));
        jPanel3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Medical History");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Diabetes:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("Bleeding Tendency:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setText("Drug Sensitivity:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("Heart Condition:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Rheumatic Fever:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("Pregnant:");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("High Blood Pressure:");

        TXTdiabetes.setText("[placeholder]");

        TXTbleeding.setText("[placeholder]");

        TXTdrugsensitivity.setText("[placeholder]");

        TXTheartcondition.setText("[placeholder]");

        TXTrheumaticfever.setText("[placeholder]");

        TXTpregnant.setText("[placeholder]");

        TXThighbloodpressure.setText("[placeholder]");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8))
                        .addGap(55, 55, 55)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TXTpregnant)
                            .addComponent(TXTrheumaticfever)
                            .addComponent(TXTheartcondition)
                            .addComponent(TXTdrugsensitivity)
                            .addComponent(TXTbleeding)
                            .addComponent(TXTdiabetes)
                            .addComponent(TXThighbloodpressure)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(92, 92, 92)
                        .addComponent(jLabel1)))
                .addContainerGap(12, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel5)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel7)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel8))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(TXTdiabetes)
                        .addGap(18, 18, 18)
                        .addComponent(TXTbleeding)
                        .addGap(18, 18, 18)
                        .addComponent(TXTdrugsensitivity)
                        .addGap(18, 18, 18)
                        .addComponent(TXTheartcondition)
                        .addGap(18, 18, 18)
                        .addComponent(TXTrheumaticfever)
                        .addGap(18, 18, 18)
                        .addComponent(TXTpregnant)
                        .addGap(18, 18, 18)
                        .addComponent(TXThighbloodpressure)))
                .addContainerGap(79, Short.MAX_VALUE))
        );

        TXTdate.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        TXTdate.setText("jLabel1");

        TXTtime.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        TXTtime.setText("jLabel1");

        jPanel5.setBackground(new java.awt.Color(0, 102, 102));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 25, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(220, 220, 220)
                                .addComponent(TXTdate)
                                .addGap(124, 124, 124)
                                .addComponent(TXTtime))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(272, 272, 272)
                        .addComponent(BTNfinishappointment, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 75, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(TXTdate, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(TXTtime)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(BTNfinishappointment, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(31, Short.MAX_VALUE))
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BTNfinishappointmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNfinishappointmentActionPerformed
        // Ask the user for the cost (optional)
        String costInput = JOptionPane.showInputDialog(this, "Enter the cost for this appointment:", "Finish Appointment", JOptionPane.PLAIN_MESSAGE);

        // If user cancels input
        if (costInput == null || costInput.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Cost is required to finish the appointment.");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {

            // Get appointment details
            String getAptSQL = "SELECT * FROM appointments WHERE appointment_id = ?";
            PreparedStatement getAptStmt = conn.prepareStatement(getAptSQL);
            getAptStmt.setInt(1, appointmentId);
            ResultSet rs = getAptStmt.executeQuery();

            if (!rs.next()) {
                JOptionPane.showMessageDialog(this, "⚠️ Appointment not found!");
                return;
            }

            int patientId = rs.getInt("patient_id");
            int serviceId = rs.getInt("service_id");
            String date = rs.getString("apt_date");
            String time = rs.getString("timeslot");


            // Insert into finished_appointments
            String insertSQL = "INSERT INTO finished_appointments (appointment_id, patient_id, service_id, date, time, cost) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertSQL);
            insertStmt.setInt(1, appointmentId);
            insertStmt.setInt(2, patientId);
            insertStmt.setInt(3, serviceId);
            insertStmt.setString(4, date);
            insertStmt.setString(5, time);
            insertStmt.setBigDecimal(6, new java.math.BigDecimal(costInput));

            int rowsInserted = insertStmt.executeUpdate();

            if (rowsInserted > 0) {
                // Delete from appointments
                String deleteSQL = "DELETE FROM appointments WHERE appointment_id = ?";
                PreparedStatement deleteStmt = conn.prepareStatement(deleteSQL);
                deleteStmt.setInt(1, appointmentId);
                deleteStmt.executeUpdate();
                deleteStmt.close();

                JOptionPane.showMessageDialog(this, "✅ Appointment marked as finished and moved to Finished Appointments!");
                B1_AdminHome adminHome = new B1_AdminHome();
                adminHome.show();
                this.dispose(); // close the window after saving
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Failed to move appointment.");
            }

            rs.close();
            getAptStmt.close();
            insertStmt.close();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "⚠️ Error finishing appointment:\n" + e.getMessage());
        }
    }//GEN-LAST:event_BTNfinishappointmentActionPerformed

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

    public void setAppointmentDetails(
        Object date,
        Object time,
        Object firstName,
        Object lastName,
        Object service,
        Object address,
        Object contact,
        Object age,
        Object sex,
        Object occupation,
        Object status
) {
    TXTdate.setText(date != null ? date.toString() : "");
    TXTtime.setText(time != null ? time.toString() : "");
    TXTpatientfullname.setText(
        (firstName != null ? firstName.toString() : "") + " " +
        (lastName != null ? lastName.toString() : "")
    );
    TXTpatientservice.setText(service != null ? service.toString() : "");
    TXTpatientAddress.setText(address != null ? address.toString() : "");
    TXTpatientcontnum.setText(contact != null ? contact.toString() : "");
    TXTpatientage.setText(age != null ? age.toString() : "");
    TXTpatientsex.setText(sex != null ? sex.toString() : "");
    TXTpatientoccupation.setText(occupation != null ? occupation.toString() : "");
    TXTpatientstatus.setText(status != null ? status.toString() : "");
}


    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new C4_FinishApt().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Address;
    private javax.swing.JLabel Age;
    private javax.swing.JButton BTNLogout;
    private javax.swing.JButton BTNaddappointment;
    private javax.swing.JButton BTNadduser;
    private javax.swing.JButton BTNfinishappointment;
    private javax.swing.JButton BTNfinishedapts;
    private javax.swing.JButton BTNhome;
    private javax.swing.JButton BTNviewarchive;
    private javax.swing.JLabel Contact;
    private javax.swing.JLabel Occupation;
    private javax.swing.JLabel Purpose;
    private javax.swing.JLabel Sex;
    private javax.swing.JLabel Status;
    private javax.swing.JLabel TXTbleeding;
    private javax.swing.JLabel TXTdate;
    private javax.swing.JLabel TXTdiabetes;
    private javax.swing.JLabel TXTdrugsensitivity;
    private javax.swing.JLabel TXTheartcondition;
    private javax.swing.JLabel TXThighbloodpressure;
    private javax.swing.JLabel TXTpatientAddress;
    private javax.swing.JLabel TXTpatientage;
    private javax.swing.JLabel TXTpatientcontnum;
    private javax.swing.JLabel TXTpatientfullname;
    private javax.swing.JLabel TXTpatientoccupation;
    private javax.swing.JLabel TXTpatientservice;
    private javax.swing.JLabel TXTpatientsex;
    private javax.swing.JLabel TXTpatientstatus;
    private javax.swing.JLabel TXTpregnant;
    private javax.swing.JLabel TXTrheumaticfever;
    private javax.swing.JLabel TXTtime;
    private javax.swing.JButton ViewUserAccounts;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JSeparator jSeparator9;
    private javax.swing.JLabel pname;
    private javax.swing.JLabel sideLogo;
    // End of variables declaration//GEN-END:variables
}
