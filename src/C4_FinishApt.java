import javax.swing.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.awt.Image;


public class C4_FinishApt extends javax.swing.JFrame {

    private int appointmentId;
    
    public C4_FinishApt() {
        setContentPane(new backgroundPanel("/images/backgroundImage.png"));
        initComponents();
        setLocationRelativeTo(null);
        
    }
    public C4_FinishApt(int appointmentId) {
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
        jPanel10 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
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
        jPanel1 = new javax.swing.JPanel();
        logo = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        BTNLogout = new javax.swing.JButton();
        BTNback = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(234, 234, 234));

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
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(34, 34, 34)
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
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TXTpatientfullname)
                    .addComponent(TXTpatientage)
                    .addComponent(TXTpatientsex)
                    .addComponent(TXTpatientoccupation)
                    .addComponent(TXTpatientstatus)
                    .addComponent(TXTpatientAddress)
                    .addComponent(TXTpatientcontnum)
                    .addComponent(TXTpatientservice))
                .addGap(55, 55, 55))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(74, 74, 74)
                        .addComponent(jLabel62))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(35, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel62)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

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

        jPanel7.setBackground(new java.awt.Color(0, 102, 102));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 34, Short.MAX_VALUE)
        );

        BTNfinishappointment.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/Submit.png"))); // NOI18N
        BTNfinishappointment.setText("Finish Appointment");
        BTNfinishappointment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNfinishappointmentActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(235, 235, 235));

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
                .addGap(40, 40, 40)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TXTpregnant)
                    .addComponent(TXTrheumaticfever)
                    .addComponent(TXTheartcondition)
                    .addComponent(TXTdrugsensitivity)
                    .addComponent(TXTbleeding)
                    .addComponent(TXTdiabetes)
                    .addComponent(TXThighbloodpressure))
                .addGap(59, 59, 59))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 319, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(106, 106, 106)
                        .addComponent(jLabel1)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(TXTdiabetes))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(TXTbleeding))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(TXTdrugsensitivity))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(TXTheartcondition))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(TXTrheumaticfever))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(TXTpregnant))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(TXThighbloodpressure))
                .addContainerGap(59, Short.MAX_VALUE))
        );

        TXTdate.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        TXTdate.setText("jLabel1");

        TXTtime.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        TXTtime.setText("jLabel1");

        jPanel1.setBackground(new java.awt.Color(0, 102, 102));

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sidepanellogo.png"))); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("TOOTHSTATION DENTAL CLINIC");

        BTNLogout.setBackground(new java.awt.Color(234, 234, 234));
        BTNLogout.setFont(new java.awt.Font("Franklin Gothic Medium Cond", 0, 16)); // NOI18N
        BTNLogout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/logoutUser.png"))); // NOI18N
        BTNLogout.setText("Logout");
        BTNLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNLogoutActionPerformed(evt);
            }
        });

        BTNback.setFont(new java.awt.Font("Franklin Gothic Medium Cond", 0, 16)); // NOI18N
        BTNback.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/UserHome.png"))); // NOI18N
        BTNback.setText("Home");
        BTNback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNbackActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(logo)
                .addGap(18, 18, 18)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 225, Short.MAX_VALUE)
                .addComponent(BTNback)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BTNLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(BTNLogout)
                        .addComponent(BTNback, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(TXTdate)
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(49, 49, 49)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TXTtime)
                            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(129, 129, 129))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(BTNfinishappointment)
                        .addGap(418, 418, 418))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TXTdate, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TXTtime))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BTNfinishappointment, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                C1_UserHome userHome = new C1_UserHome();
                userHome.show();
                dispose(); // close the window after saving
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
            new A_LoginPage().setVisible(true);
            dispose();}
    }//GEN-LAST:event_BTNLogoutActionPerformed

    private void BTNbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNbackActionPerformed
        C1_UserHome userHome = new C1_UserHome(); // create instance of user home
        userHome.setVisible(true); // show user home
        this.dispose(); // close the current form
    }//GEN-LAST:event_BTNbackActionPerformed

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
    private javax.swing.JButton BTNback;
    private javax.swing.JButton BTNfinishappointment;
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
    private javax.swing.JLabel jLabel1;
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
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel logo;
    private javax.swing.JLabel pname;
    // End of variables declaration//GEN-END:variables
}
