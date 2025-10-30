import com.toedter.calendar.JCalendar;
import java.util.Date;
import java.awt.*;
import java.sql.*;
import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;






public class C2_AddAppointment extends javax.swing.JFrame {
    private java.util.Set<String> takenSlots = new java.util.HashSet<>();
    

    public C2_AddAppointment() {
        setContentPane(new backgroundPanel("/images/backgroundImage.png"));
        initComponents();
        setLocationRelativeTo(null);

        // Create calendar and block past days
        JCalendar calendar = new JCalendar();
        calendar.setMinSelectableDate(new java.util.Date());

        // Add calendar to the panel
        aptDate.setLayout(new BorderLayout());
        aptDate.add(calendar, BorderLayout.CENTER);
        aptDate.revalidate();
        aptDate.repaint();

        // Refresh available time slots when user changes date
        calendar.addPropertyChangeListener("calendar", evt -> {
            Date selectedDate = calendar.getDate();
            updateAvailableTimeSlots(selectedDate);
        });

        // ✅ Add this ONCE: handle time slot clicks
        LISTtimeslots.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                String selectedSlot = LISTtimeslots.getSelectedValue();
                if (selectedSlot == null) return;

                Date selectedDate = calendar.getDate();
                if (selectedDate == null) return;

                LocalDate today = LocalDate.now();
                LocalTime now = LocalTime.now();
                LocalDate selected = selectedDate.toInstant()
                        .atZone(ZoneId.systemDefault()).toLocalDate();

                boolean isPastDate = selected.isBefore(today);
                boolean isTaken = takenSlots.contains(selectedSlot);
                boolean isPastTime = false;

                if (!isPastDate && selected.equals(today)) {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
                    LocalTime slotTime = LocalTime.parse(selectedSlot, formatter);
                    if (slotTime.isBefore(now)) {
                        isPastTime = true;
                    }
                }

                if (isPastDate) {
                    JOptionPane.showMessageDialog(null, "You cannot book past dates!");
                    LISTtimeslots.clearSelection();
                } else if (isTaken) {
                    JOptionPane.showMessageDialog(null, "This timeslot is already taken!");
                    LISTtimeslots.clearSelection();
                } else if (isPastTime) {
                    JOptionPane.showMessageDialog(null, "You cannot book a past timeslot!");
                    LISTtimeslots.clearSelection();
                }
            }

    });

    }
        private void updateAvailableTimeSlots(Date selectedDate) {
        if (selectedDate == null) {
            JOptionPane.showMessageDialog(this, "Please select a date first.");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            java.sql.Date sqlDate = new java.sql.Date(selectedDate.getTime());

            // Get all taken timeslots for the selected date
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

            // All possible timeslots
            String[] allSlots = {
                "09:00 AM", "10:00 AM", "11:00 AM",
                "01:00 PM", "02:00 PM", "03:00 PM",
                "04:00 PM"
            };

            // Get current date and time
            LocalDate today = LocalDate.now();
            LocalTime now = LocalTime.now();
            LocalDate selected = selectedDate.toInstant()
                .atZone(ZoneId.systemDefault()).toLocalDate();

            // Always display all time slots
            LISTtimeslots.setListData(allSlots);

            // Custom renderer to gray out taken or past slots
            LISTtimeslots.setCellRenderer(new javax.swing.DefaultListCellRenderer() {
                @Override
                public java.awt.Component getListCellRendererComponent(
                    javax.swing.JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                    java.awt.Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                    String slot = value.toString();
                    boolean isTaken = takenSlots.contains(slot);
                    boolean isPast = false;

                    // Check if the selected date is today and time already passed
                    if (selected.equals(today)) {
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
                        LocalTime slotTime = LocalTime.parse(slot, formatter);
                        if (slotTime.isBefore(now)) {
                            isPast = true;
                        }
                    }

                    // Gray out taken or past timeslots
                    if (isTaken || isPast) {
                        c.setForeground(Color.GRAY);
                    } else {
                        c.setForeground(Color.BLACK);
                    }

                    return c;
                }
            });

            // Add click listener for taken or past timeslots
            LISTtimeslots.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent evt) {
                    String selectedSlot = LISTtimeslots.getSelectedValue();
                    if (selectedSlot != null) {
                        boolean isTaken = takenSlots.contains(selectedSlot);
                        boolean isPast = false;

                        if (selected.equals(today)) {
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
                            LocalTime slotTime = LocalTime.parse(selectedSlot, formatter);
                            if (slotTime.isBefore(now)) {
                                isPast = true;
                            }
                        }

                        if (isTaken) {
                            JOptionPane.showMessageDialog(null, "This timeslot is already taken!");
                            LISTtimeslots.clearSelection();
                        } else if (isPast) {
                            JOptionPane.showMessageDialog(null, "You cannot book a past timeslot!");
                            LISTtimeslots.clearSelection();
                        }
                    }
                }
            });

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error checking available timeslots: " + e.getMessage());
        }
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        FLDcontactnumber = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        FLDoccupation = new javax.swing.JTextField();
        FLDage = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        FLDmiddle = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        CBsex = new javax.swing.JComboBox<>();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        FLDfirstname = new javax.swing.JTextField();
        status = new javax.swing.JComboBox<>();
        jLabel22 = new javax.swing.JLabel();
        FLDlastname = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        FLDaddress = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        CHECKbleeding = new javax.swing.JCheckBox();
        CHECKdiabetes = new javax.swing.JCheckBox();
        CHECKheartcondition = new javax.swing.JCheckBox();
        CHECKdrugsensitivity = new javax.swing.JCheckBox();
        CHECKhighblood = new javax.swing.JCheckBox();
        CHECKrheumaticfever = new javax.swing.JCheckBox();
        CHECKpregnant = new javax.swing.JCheckBox();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        aptDate = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        LISTservices = new javax.swing.JList<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        LISTtimeslots = new javax.swing.JList<>();
        BTNsubmit = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jSeparator2 = new javax.swing.JSeparator();
        jPanel10 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        logo2 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        BTNLogout2 = new javax.swing.JButton();
        BTNback2 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel4.setBackground(java.awt.Color.white);
        jPanel4.setOpaque(false);

        FLDcontactnumber.setText("Contact Number");
        FLDcontactnumber.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                FLDcontactnumberFocusGained(evt);
            }
        });

        jLabel14.setText("Occupation");

        FLDoccupation.setText("Occupation");
        FLDoccupation.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                FLDoccupationFocusGained(evt);
            }
        });

        FLDage.setText("Age");
        FLDage.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                FLDageFocusGained(evt);
            }
        });

        jLabel16.setText("Age:");

        FLDmiddle.setText("M.I.");
        FLDmiddle.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                FLDmiddleFocusGained(evt);
            }
        });
        FLDmiddle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FLDmiddleActionPerformed(evt);
            }
        });

        jLabel17.setText("Sex:");

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel18.setText("PATIENT'S DATA");

        CBsex.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Female", "Male" }));

        jLabel19.setText("Address:");

        jLabel20.setText("First Name:");

        jLabel21.setText("Status:");

        FLDfirstname.setText("First Name");
        FLDfirstname.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                FLDfirstnameFocusGained(evt);
            }
        });

        status.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Single", "Married", "Separated", "Widowed" }));

        jLabel22.setText("Last Name:");

        FLDlastname.setText("Last Name");
        FLDlastname.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                FLDlastnameFocusGained(evt);
            }
        });

        jLabel23.setText("Middle Initial:");

        FLDaddress.setText("Address");
        FLDaddress.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                FLDaddressFocusGained(evt);
            }
        });

        jLabel24.setText("Contact Number");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel21)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel14)
                            .addComponent(FLDcontactnumber, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(FLDage, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel16)
                            .addComponent(jLabel17)))
                    .addComponent(jLabel24)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel19)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel20)
                                .addComponent(FLDfirstname, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel4Layout.createSequentialGroup()
                                    .addGap(18, 18, 18)
                                    .addComponent(jLabel18))
                                .addGroup(jPanel4Layout.createSequentialGroup()
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                            .addGap(18, 18, 18)
                                            .addComponent(jLabel22))
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                            .addGap(18, 18, 18)
                                            .addComponent(FLDlastname, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGap(18, 18, 18)
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel23)
                                        .addComponent(FLDmiddle, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addComponent(FLDaddress)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                            .addComponent(FLDoccupation, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(CBsex, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(status, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel18)
                .addGap(28, 28, 28)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel20)
                            .addComponent(jLabel22))
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(FLDlastname, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(FLDfirstname, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel23)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(FLDmiddle, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel19)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FLDaddress, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(FLDcontactnumber, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(FLDage, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(jLabel17))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(FLDoccupation, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CBsex, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel21)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(status, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setOpaque(false);

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel13.setText("PREVIOUS MEDICAL HISTORY");

        CHECKbleeding.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        CHECKbleeding.setText("Bleeding Tendency");
        CHECKbleeding.setContentAreaFilled(false);
        CHECKbleeding.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CHECKbleedingActionPerformed(evt);
            }
        });

        CHECKdiabetes.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        CHECKdiabetes.setText("Diabetes");
        CHECKdiabetes.setContentAreaFilled(false);
        CHECKdiabetes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CHECKdiabetesActionPerformed(evt);
            }
        });

        CHECKheartcondition.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        CHECKheartcondition.setText("Heart Condition");
        CHECKheartcondition.setContentAreaFilled(false);
        CHECKheartcondition.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CHECKheartconditionActionPerformed(evt);
            }
        });

        CHECKdrugsensitivity.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        CHECKdrugsensitivity.setText("Drug Sensitivity");
        CHECKdrugsensitivity.setContentAreaFilled(false);
        CHECKdrugsensitivity.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CHECKdrugsensitivityActionPerformed(evt);
            }
        });

        CHECKhighblood.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        CHECKhighblood.setText("High Blood Pressure");
        CHECKhighblood.setContentAreaFilled(false);
        CHECKhighblood.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CHECKhighbloodActionPerformed(evt);
            }
        });

        CHECKrheumaticfever.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        CHECKrheumaticfever.setText("Rheumatic Fever");
        CHECKrheumaticfever.setContentAreaFilled(false);
        CHECKrheumaticfever.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CHECKrheumaticfeverActionPerformed(evt);
            }
        });

        CHECKpregnant.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        CHECKpregnant.setText("Pregnant");
        CHECKpregnant.setContentAreaFilled(false);
        CHECKpregnant.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CHECKpregnantActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(CHECKbleeding))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(CHECKdrugsensitivity, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(CHECKdiabetes, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(CHECKheartcondition, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(CHECKrheumaticfever, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(CHECKpregnant, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(CHECKhighblood))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel13)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel13)
                .addGap(30, 30, 30)
                .addComponent(CHECKdiabetes, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(CHECKbleeding, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(CHECKdrugsensitivity, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(CHECKheartcondition, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(CHECKrheumaticfever, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(CHECKpregnant, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(CHECKhighblood, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        jLabel1.setText("Schedule Appointment");

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Choose Appointment Date:");

        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));

        aptDate.setBackground(new java.awt.Color(204, 204, 204));
        aptDate.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                aptDateMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout aptDateLayout = new javax.swing.GroupLayout(aptDate);
        aptDate.setLayout(aptDateLayout);
        aptDateLayout.setHorizontalGroup(
            aptDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 246, Short.MAX_VALUE)
        );
        aptDateLayout.setVerticalGroup(
            aptDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        LISTservices.setBackground(new java.awt.Color(228, 233, 237));
        LISTservices.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LISTservices.setForeground(new java.awt.Color(0, 0, 51));
        LISTservices.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Check-Up", "Cleaning", "Filling", "Extraction", "Sealants", "X-rays", "Dentures", "Root Canal", "Teeth Whitening", "Braces / Aligners", "Deep Cleaning", "Gum Treatment", "Dental Implants", "Veneers" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        LISTservices.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        LISTservices.setAutoscrolls(false);
        jScrollPane1.setViewportView(LISTservices);

        LISTtimeslots.setBackground(new java.awt.Color(228, 233, 237));
        LISTtimeslots.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LISTtimeslots.setForeground(new java.awt.Color(0, 0, 51));
        LISTtimeslots.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "09:00 AM", "10:00 AM", "11:00 AM", "01:00 PM", "02:00 PM", "03:00 PM", "04:00 PM", "05:00 PM", "" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        LISTtimeslots.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        LISTtimeslots.setAutoscrolls(false);
        jScrollPane2.setViewportView(LISTtimeslots);

        BTNsubmit.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        BTNsubmit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/submit (1).png"))); // NOI18N
        BTNsubmit.setText("Submit");
        BTNsubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNsubmitActionPerformed(evt);
            }
        });

        jLabel3.setText("Services:");

        jLabel4.setText("Time Slots:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(38, 38, 38)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel3)
                            .addGap(144, 144, 144)
                            .addComponent(jLabel4))))
                .addGap(0, 16, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(83, 83, 83))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(aptDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(69, 69, 69))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(BTNsubmit, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(134, 134, 134))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel2)
                .addGap(24, 24, 24)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(aptDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30)
                .addComponent(BTNsubmit)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
            .addGap(0, 29, Short.MAX_VALUE)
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

        jPanel6.setBackground(new java.awt.Color(0, 102, 102));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("TOOTHSTATION DENTAL CLINIC");

        BTNLogout2.setBackground(new java.awt.Color(234, 234, 234));
        BTNLogout2.setFont(new java.awt.Font("Franklin Gothic Medium Cond", 0, 16)); // NOI18N
        BTNLogout2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/logoutUser.png"))); // NOI18N
        BTNLogout2.setText("Logout");
        BTNLogout2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNLogoutActionPerformed(evt);
            }
        });

        BTNback2.setFont(new java.awt.Font("Franklin Gothic Medium Cond", 0, 16)); // NOI18N
        BTNback2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/UserHome.png"))); // NOI18N
        BTNback2.setText("Home");
        BTNback2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTNbackActionPerformed(evt);
            }
        });

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sidepanellogo.png"))); // NOI18N

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(logo2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(BTNback2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BTNLogout2, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BTNLogout2)
                    .addComponent(BTNback2, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(logo2, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jLabel1)
                        .addGap(33, 33, 33)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel1)
                            .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 24, Short.MAX_VALUE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void FLDmiddleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FLDmiddleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_FLDmiddleActionPerformed

    private void CHECKbleedingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CHECKbleedingActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CHECKbleedingActionPerformed

    private void CHECKdiabetesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CHECKdiabetesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CHECKdiabetesActionPerformed

    private void CHECKheartconditionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CHECKheartconditionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CHECKheartconditionActionPerformed

    private void CHECKdrugsensitivityActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CHECKdrugsensitivityActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CHECKdrugsensitivityActionPerformed

    private void CHECKhighbloodActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CHECKhighbloodActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CHECKhighbloodActionPerformed

    private void CHECKrheumaticfeverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CHECKrheumaticfeverActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CHECKrheumaticfeverActionPerformed

    private void CHECKpregnantActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CHECKpregnantActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CHECKpregnantActionPerformed

    private void aptDateMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_aptDateMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_aptDateMouseClicked

    private void BTNsubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNsubmitActionPerformed
        // Collect patient info
        String firstName = FLDfirstname.getText();
        String lastName = FLDlastname.getText();
        String middle = FLDmiddle.getText();
        String address = FLDaddress.getText();
        String contact = FLDcontactnumber.getText();
        String age = FLDage.getText();
        String sex = CBsex.getSelectedItem().toString();
        String occupationText = FLDoccupation.getText();
        String statusText = status.getSelectedItem().toString();

        // Collect medical history
        String diabetes = CHECKdiabetes.isSelected() ? "Yes" : "No";
        String bleeding = CHECKbleeding.isSelected() ? "Yes" : "No";
        String drugSensitivity = CHECKdrugsensitivity.isSelected() ? "Yes" : "No";
        String heartCondition = CHECKheartcondition.isSelected() ? "Yes" : "No";
        String highBlood = CHECKhighblood.isSelected() ? "Yes" : "No";
        String rheumaticFever = CHECKrheumaticfever.isSelected() ? "Yes" : "No";
        String pregnant = CHECKpregnant.isSelected() ? "Yes" : "No";

        // Collect appointment info
        Date selectedDate = ((JCalendar)aptDate.getComponent(0)).getDate(); // assumes calendar is first component
        java.sql.Date sqlDate = new java.sql.Date(selectedDate.getTime());
        String service = LISTservices.getSelectedValue();
        String timeslot = LISTtimeslots.getSelectedValue();

        try {
            Connection conn = DatabaseConnection.getConnection();

            // 1️⃣ Insert into patients table
            String insertPatient = "INSERT INTO patients (first_name, last_name, middle, address, contact, age, sex, occupation, status) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst1 = conn.prepareStatement(insertPatient, PreparedStatement.RETURN_GENERATED_KEYS);
            pst1.setString(1, firstName);
            pst1.setString(2, lastName);
            pst1.setString(3, middle);
            pst1.setString(4, address);
            pst1.setString(5, contact);
            pst1.setString(6, age);
            pst1.setString(7, sex);
            pst1.setString(8, occupationText);
            pst1.setString(9, statusText);
            pst1.executeUpdate();

            ResultSet rs1 = pst1.getGeneratedKeys();
            int patientId = -1;
            if (rs1.next()) {
                patientId = rs1.getInt(1);
            }

            // 2️⃣ Insert into medical_history
            String insertHistory = "INSERT INTO medical_history (patient_id, diabetes, bleeding, drug_sensitivity, heart_condition, high_blood, rheumatic_fever, pregnant) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst2 = conn.prepareStatement(insertHistory, PreparedStatement.RETURN_GENERATED_KEYS);
            pst2.setInt(1, patientId);
            pst2.setString(2, diabetes);
            pst2.setString(3, bleeding);
            pst2.setString(4, drugSensitivity);
            pst2.setString(5, heartCondition);
            pst2.setString(6, highBlood);
            pst2.setString(7, rheumaticFever);
            pst2.setString(8, pregnant);
            pst2.executeUpdate();

            ResultSet rs2 = pst2.getGeneratedKeys();
            int historyId = -1;
            if (rs2.next()) {
                historyId = rs2.getInt(1);
            }

            // 3️⃣ Get service_id from the selected service name
            String getServiceId = "SELECT service_id FROM services WHERE service_name = ?";
            PreparedStatement pstService = conn.prepareStatement(getServiceId);
            pstService.setString(1, service); // `service` is the selected value from LISTservices
            ResultSet rsService = pstService.executeQuery();

            int serviceId = -1;
            if (rsService.next()) {
                serviceId = rsService.getInt("service_id");
            }

            // 4️⃣ Insert into appointments (link patient + history + service)
            String insertAppointment = "INSERT INTO appointments (patient_id, history_id, service_id, timeslot, apt_date) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst3 = conn.prepareStatement(insertAppointment);
            pst3.setInt(1, patientId);
            pst3.setInt(2, historyId);
            pst3.setInt(3, serviceId); // ✅ now correct type
            pst3.setString(4, timeslot);
            pst3.setDate(5, sqlDate);
            pst3.executeUpdate();

            JOptionPane.showMessageDialog(null, "Appointment successfully added!");
            
            C1_UserHome userhomep = new C1_UserHome();
            userhomep.show();
            dispose();


            pst1.close();
            pst2.close();
            pst3.close();
            pstService.close();
            conn.close();
            
            
            
            

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_BTNsubmitActionPerformed

    private void FLDfirstnameFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_FLDfirstnameFocusGained
        FLDfirstname.setText("");
    }//GEN-LAST:event_FLDfirstnameFocusGained

    private void FLDlastnameFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_FLDlastnameFocusGained
        FLDlastname.setText("");
    }//GEN-LAST:event_FLDlastnameFocusGained

    private void FLDmiddleFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_FLDmiddleFocusGained
        FLDmiddle.setText("");
    }//GEN-LAST:event_FLDmiddleFocusGained

    private void FLDaddressFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_FLDaddressFocusGained
        FLDaddress.setText("");
    }//GEN-LAST:event_FLDaddressFocusGained

    private void FLDcontactnumberFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_FLDcontactnumberFocusGained
        FLDcontactnumber.setText("");
    }//GEN-LAST:event_FLDcontactnumberFocusGained

    private void FLDageFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_FLDageFocusGained
        FLDage.setText("");
    }//GEN-LAST:event_FLDageFocusGained

    private void FLDoccupationFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_FLDoccupationFocusGained
        FLDoccupation.setText("");
    }//GEN-LAST:event_FLDoccupationFocusGained

    private void BTNbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNbackActionPerformed
        C1_UserHome userHome = new C1_UserHome(); // create instance of user home
        userHome.setVisible(true); // show user home
        this.dispose(); // close the current form
    }//GEN-LAST:event_BTNbackActionPerformed

    private void BTNLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTNLogoutActionPerformed
        int confirm = javax.swing.JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Confirm Logout", javax.swing.JOptionPane.YES_NO_OPTION);
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            new A_LoginPage().setVisible(true);
            dispose();}
    }//GEN-LAST:event_BTNLogoutActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new C2_AddAppointment().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTNLogout2;
    private javax.swing.JButton BTNback2;
    private javax.swing.JButton BTNsubmit;
    private javax.swing.JComboBox<String> CBsex;
    private javax.swing.JCheckBox CHECKbleeding;
    private javax.swing.JCheckBox CHECKdiabetes;
    private javax.swing.JCheckBox CHECKdrugsensitivity;
    private javax.swing.JCheckBox CHECKheartcondition;
    private javax.swing.JCheckBox CHECKhighblood;
    private javax.swing.JCheckBox CHECKpregnant;
    private javax.swing.JCheckBox CHECKrheumaticfever;
    private javax.swing.JTextField FLDaddress;
    private javax.swing.JTextField FLDage;
    private javax.swing.JTextField FLDcontactnumber;
    private javax.swing.JTextField FLDfirstname;
    private javax.swing.JTextField FLDlastname;
    private javax.swing.JTextField FLDmiddle;
    private javax.swing.JTextField FLDoccupation;
    private javax.swing.JList<String> LISTservices;
    private javax.swing.JList<String> LISTtimeslots;
    private javax.swing.JPanel aptDate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel logo2;
    private javax.swing.JComboBox<String> status;
    // End of variables declaration//GEN-END:variables
}
