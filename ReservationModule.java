import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.io.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReservationModule {
    
    private ArrayList<Reservation> reservationList;
    private int idCounter;

    // GUI Components
    private JFrame frame;
    private JTextField txtName, txtPhone, txtEmail, txtPax, txtCheckIn, txtCheckOut, txtSearchId;
    private JComboBox<String> comboRoomType;
    private JTextArea displayArea;
    private JButton btnSubmit, btnSearch;

    public ReservationModule() {
        this.reservationList = new ArrayList<>();
        this.idCounter = 1001;
        
        loadReservationsFromFile(); 
        createAndShowGUI();
    }

    // =========================================================================
    // FILE HANDLING
    // =========================================================================
    public void saveReservationsToFile() {
        try {
            FileWriter fw = new FileWriter("reservations.txt", false);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Reservation res : reservationList) {
                String line = res.getName() + "|" +
                              res.getPhoneNumber() + "|" +
                              res.getEmail() + "|" +
                              res.getPax() + "|" +
                              res.getCheckInDate() + "|" +
                              res.getCheckOutDate() + "|" +
                              res.getNights() + "|" +
                              res.getRoomType() + "|" +
                              res.getRoomNumber() + "|" +
                              res.getReservationId() + "|" +
                              res.getPaidStatus();
                bw.write(line);
                bw.newLine();
            }
            bw.close();
        } catch (IOException ex) {
            displayArea.setText("[SYSTEM ERROR] Failed to write data to file.");
        }
    }

    public void loadReservationsFromFile() {
        File file = new File("reservations.txt");
        if (!file.exists()) return;

        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                
                String name = data[0];
                String phone = data[1];
                String email = data[2];
                int pax = Integer.parseInt(data[3]);
                LocalDate inDate = LocalDate.parse(data[4]);
                LocalDate outDate = LocalDate.parse(data[5]);
                int nights = Integer.parseInt(data[6]);
                String roomType = data[7];
                String roomNum = data[8];
                String id = data[9];
                String paid = data[10];

                Reservation loadedRes = new Reservation(name, phone, email, pax, inDate, outDate, nights, roomType, roomNum);
                loadedRes.setReservationId(id);
                loadedRes.setPaidStatus(paid);
                reservationList.add(loadedRes);

                int currentNumericId = Integer.parseInt(id.replace("RES", ""));
                if (currentNumericId >= idCounter) {
                    idCounter = currentNumericId + 1;
                }
            }
            br.close();
        } catch (Exception ex) {
            System.out.println("No history file loaded or file format mismatch.");
        }
    }

    // =========================================================================
    // GUI FRAME LAYOUT
    // =========================================================================
    private void createAndShowGUI() {
        frame = new JFrame("Hotel Room Management System - Reservation Module");
        frame.setSize(750, 450);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // --- LEFT INPUT SIDE ---
        JLabel lblTitle1 = new JLabel("--- Guest Registration ---");
        lblTitle1.setBounds(20, 10, 200, 20);
        frame.add(lblTitle1);

        JLabel lblName = new JLabel("Guest Name:");
        lblName.setBounds(20, 40, 100, 20);
        frame.add(lblName);
        txtName = new JTextField();
        txtName.setBounds(130, 40, 150, 20);
        frame.add(txtName);

        JLabel lblPhone = new JLabel("Phone Number:");
        lblPhone.setBounds(20, 70, 100, 20);
        frame.add(lblPhone);
        txtPhone = new JTextField();
        txtPhone.setBounds(130, 70, 150, 20);
        frame.add(txtPhone);

        JLabel lblEmail = new JLabel("Email Address:");
        lblEmail.setBounds(20, 100, 100, 20);
        frame.add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(130, 100, 150, 20);
        frame.add(txtEmail);

        JLabel lblPax = new JLabel("Number of Pax:");
        lblPax.setBounds(20, 130, 100, 20);
        frame.add(lblPax);
        txtPax = new JTextField();
        txtPax.setBounds(130, 130, 150, 20);
        frame.add(txtPax);

        JLabel lblRoomType = new JLabel("Room Type:");
        lblRoomType.setBounds(20, 160, 100, 20);
        frame.add(lblRoomType);
        String[] roomTypes = {"Single", "Double", "Twin", "Family", "Suite"};
        comboRoomType = new JComboBox<>(roomTypes);
        comboRoomType.setBounds(130, 160, 150, 20);
        frame.add(comboRoomType);

        // NEW FIELD: Check-In Date
        JLabel lblCheckIn = new JLabel("Check-In (YYYY-MM-DD):");
        lblCheckIn.setBounds(20, 190, 150, 20);
        frame.add(lblCheckIn);
        txtCheckIn = new JTextField("2026-06-24"); // Default placeholder format
        txtCheckIn.setBounds(175, 190, 105, 20);
        frame.add(txtCheckIn);

        // NEW FIELD: Check-Out Date
        JLabel lblCheckOut = new JLabel("Check-Out (YYYY-MM-DD):");
        lblCheckOut.setBounds(20, 220, 150, 20);
        frame.add(lblCheckOut);
        txtCheckOut = new JTextField("2026-06-27"); // Default placeholder format
        txtCheckOut.setBounds(175, 220, 105, 20);
        frame.add(txtCheckOut);

        btnSubmit = new JButton("Confirm Booking");
        btnSubmit.setBounds(20, 260, 260, 30);
        frame.add(btnSubmit);

        // --- RIGHT DISPLAY SIDE ---
        JLabel lblTitle2 = new JLabel("--- Search & System Output ---");
        lblTitle2.setBounds(350, 10, 200, 20);
        frame.add(lblTitle2);

        JLabel lblSearch = new JLabel("Enter ID to Search:");
        lblSearch.setBounds(350, 40, 120, 20);
        frame.add(lblSearch);
        txtSearchId = new JTextField();
        txtSearchId.setBounds(470, 40, 120, 20);
        frame.add(txtSearchId);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(600, 40, 100, 20);
        frame.add(btnSearch);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        
        // 1. Give it the clean, matching monospaced font
        displayArea.setFont(new java.awt.Font("Consolas", java.awt.Font.PLAIN, 12));

        // 2. Put the text area INSIDE a scroll pane box and set the bounds on the box
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(350, 80, 360, 300); 
        frame.add(scrollPane); // <-- We add the scrollPane to the frame instead of the displayArea

        displayArea.setText("System Online.\nLoaded " + reservationList.size() + " active bookings from disk.");

        // =========================================================================
        // LISTENERS
        // =========================================================================
        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = txtName.getText();
                    String phone = txtPhone.getText();
                    String email = txtEmail.getText();
                    int pax = Integer.parseInt(txtPax.getText());
                    String roomType = comboRoomType.getSelectedItem().toString();
                    LocalDate checkIn = LocalDate.parse(txtCheckIn.getText());
                    LocalDate checkOut = LocalDate.parse(txtCheckOut.getText());
                    int nights = (int) ChronoUnit.DAYS.between(checkIn, checkOut);

                    // Input Validation Check
                    if (nights <= 0) {
                        displayArea.setText("[ERROR] Check-Out date must be at least 1 night after Check-In date.");
                        return;
                    }

                    String roomNumber = "RM-" + (101 + reservationList.size()); // To be replaced by functions from Room Status Module

                    Reservation newBooking = new Reservation(name, phone, email, pax, checkIn, checkOut, nights, roomType, roomNumber);

                    String generatedId = "RES" + idCounter;
                    idCounter++;
                    newBooking.setReservationId(generatedId);

                    reservationList.add(newBooking);
                    saveReservationsToFile();

                    // 3. SHOW ON THE CONFIRMATION PAGE
                    displayArea.setText("\n                  BOOKING CONFIRM!            \n" + 
                                        "   =============================================\n" +
                                        "                   DYNAMOS HOTEL                \n" +
                                        "                  BOOKING DETAILS               \n" +
                                        "   =============================================\n" +
                                        "      PAID STATUS  : " + newBooking.getPaidStatus() + "\n" +
                                        "      REFT ID      : " + generatedId + "\n" +
                                        "      DATE ISSUED  : " + LocalDate.now() + "\n" +
                                        "   ---------------------------------------------\n" +
                                        "      GUEST INFORMATION\n" +
                                        "   ---------------------------------------------\n" +
                                        "      Full Name    : " + name + "\n" +
                                        "      Contact No   : " + phone + "\n" +
                                        "      Email        : " + email + "\n" +
                                        "      Total Pax    : " + pax + " Guest(s)\n" +
                                        "   ---------------------------------------------\n" +
                                        "      RESERVATION ALLOCATION\n" +
                                        "   ---------------------------------------------\n" +
                                        "      Room Type    : " + roomType + " Room\n" +
                                        "      Room Number  : " + roomNumber + "\n" +
                                        "      Check-In     : " + checkIn + " (14:00 PM)\n" +
                                        "      Check-Out    : " + checkOut + " (12:00 PM)\n" +
                                        "      Total Nights : " + nights + "\n" +
                                        "   =============================================\n" +
                                        "           Thank you for booking with us!       \n" +
                                        "      Please present this ID upon checking in   \n" +
                                        "   =============================================\n" + "\n" +
                                        "   [SYSTEM]: Saved to disk log successfully.");
                    
                    clearInputFields();

                } catch (Exception ex) {
                    displayArea.setText("[INPUT ERROR] Please check your entry formats.\nDates must be strictly YYYY-MM-DD.\nPax must be numbers.");
                }
            }
        });

        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String searchId = txtSearchId.getText();
                boolean found = false;

                for (Reservation res : reservationList) {
                    if (res.getReservationId().equalsIgnoreCase(searchId)) {
                        displayArea.setText("=== RESERVATION FOUND ===\n" +
                                           "ID: " + res.getReservationId() + "\n" +
                                           "Paid Status: " + res.getPaidStatus() + "\n" +
                                           "Name: " + res.getName() + "\n" +
                                           "Phone: " + res.getPhoneNumber() + "\n" +
                                           "Email: " + res.getEmail() + "\n" +
                                           "Pax Accommodated: " + res.getPax() + "\n" +
                                           "Check In Date: " + res.getCheckInDate() + "\n" +
                                           "Check Out Date: " + res.getCheckOutDate() + "\n" +
                                           "Total Nights: " + res.getNights() + "\n" +
                                           "Room Category: " + res.getRoomType() + "\n" +
                                           "Assigned Room: " + res.getRoomNumber());
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    displayArea.setText("[ERROR] Reservation ID " + searchId + " does not exist in disk logs.");
                }
            }
        });

        frame.setVisible(true);
    }

    private void clearInputFields() {
        txtName.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtPax.setText("");
        // Leave dates alone so user doesn't have to retype everything for consecutive entries
    }

    public static void main(String[] args) {
        new ReservationModule();
    }
}