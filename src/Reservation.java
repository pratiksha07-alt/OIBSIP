
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import javax.swing.*;

public class Reservation {

    private JFrame frame;
    private JTextField passengerField;
    private JTextField trainNumberField;
    private JTextField trainNameField;
    private JTextField dateField;
    private JTextField sourceField;
    private JTextField destinationField;
    private JComboBox<String> classBox;

    public Reservation() {

        frame = new JFrame("Ticket Reservation");

        JLabel title = new JLabel("BOOK YOUR TRAIN TICKET");
        JLabel passengerLabel = new JLabel("Passenger Name:");
        JLabel trainNumberLabel = new JLabel("Train Number:");
        JLabel trainNameLabel = new JLabel("Train Name:");
        JLabel classLabel = new JLabel("Class Type:");
        JLabel dateLabel = new JLabel("Journey Date (YYYY-MM-DD):");
        JLabel sourceLabel = new JLabel("Source:");
        JLabel destinationLabel = new JLabel("Destination:");

        passengerField = new JTextField();
        trainNumberField = new JTextField();
        trainNameField = new JTextField();
        dateField = new JTextField();
        sourceField = new JTextField();
        destinationField = new JTextField();

        trainNameField.setEditable(false);
        sourceField.setEditable(false);
        destinationField.setEditable(false);

        classBox = new JComboBox<>(
                new String[]{"Sleeper", "AC", "General", "First Class"});

        JButton fetchButton = new JButton("Fetch Train");
        JButton bookButton = new JButton("Book Ticket");

        title.setBounds(130, 20, 250, 30);

        passengerLabel.setBounds(40, 70, 180, 25);
        passengerField.setBounds(220, 70, 180, 25);

        trainNumberLabel.setBounds(40, 110, 180, 25);
        trainNumberField.setBounds(220, 110, 180, 25);

        fetchButton.setBounds(220, 145, 120, 30);

        trainNameLabel.setBounds(40, 185, 180, 25);
        trainNameField.setBounds(220, 185, 180, 25);

        classLabel.setBounds(40, 225, 180, 25);
        classBox.setBounds(220, 225, 180, 25);

        dateLabel.setBounds(40, 265, 180, 25);
        dateField.setBounds(220, 265, 180, 25);

        sourceLabel.setBounds(40, 305, 180, 25);
        sourceField.setBounds(220, 305, 180, 25);

        destinationLabel.setBounds(40, 345, 180, 25);
        destinationField.setBounds(220, 345, 180, 25);

        bookButton.setBounds(150, 400, 150, 35);

        frame.add(title);
        frame.add(passengerLabel);
        frame.add(passengerField);
        frame.add(trainNumberLabel);
        frame.add(trainNumberField);
        frame.add(fetchButton);
        frame.add(trainNameLabel);
        frame.add(trainNameField);
        frame.add(classLabel);
        frame.add(classBox);
        frame.add(dateLabel);
        frame.add(dateField);
        frame.add(sourceLabel);
        frame.add(sourceField);
        frame.add(destinationLabel);
        frame.add(destinationField);
        frame.add(bookButton);

        // Fetch train details
        fetchButton.addActionListener(e -> fetchTrain());

        // Book ticket
        bookButton.addActionListener(e -> bookTicket());

        frame.setSize(480, 510);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }

    private void fetchTrain() {

        String trainNumber = trainNumberField.getText().trim();

        if (trainNumber.isEmpty()) {
            JOptionPane.showMessageDialog(frame,
                    "Please enter train number!");
            return;
        }

        try {
            int number = Integer.parseInt(trainNumber);

            String sql = "SELECT * FROM trains WHERE train_number = ?";

            try (Connection con = Database.connect();
                 PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setInt(1, number);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    trainNameField.setText(rs.getString("train_name"));
                    sourceField.setText(rs.getString("source"));
                    destinationField.setText(rs.getString("destination"));

                    JOptionPane.showMessageDialog(frame,
                            "Train details fetched successfully!");
                } else {
                    trainNameField.setText("");
                    sourceField.setText("");
                    destinationField.setText("");

                    JOptionPane.showMessageDialog(frame,
                            "Train not found!");
                }
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame,
                    "Train number must be numeric!");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void bookTicket() {

        String passenger = passengerField.getText().trim();
        String trainNumber = trainNumberField.getText().trim();
        String trainName = trainNameField.getText().trim();
        String journeyDate = dateField.getText().trim();
        String source = sourceField.getText().trim();
        String destination = destinationField.getText().trim();
        String classType = (String) classBox.getSelectedItem();

        if (passenger.isEmpty() || trainNumber.isEmpty()
                || trainName.isEmpty() || journeyDate.isEmpty()
                || source.isEmpty() || destination.isEmpty()) {

            JOptionPane.showMessageDialog(frame,
                    "Please fill all required fields!");
            return;
        }

        try {
            LocalDate.parse(journeyDate);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame,
                    "Enter date in YYYY-MM-DD format!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(frame,
                "Confirm your ticket booking?",
                "Booking Confirmation",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "INSERT INTO reservations "
                + "(passenger_name, train_number, class_type, "
                + "journey_date, source, destination) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = Database.connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, passenger);
            pst.setInt(2, Integer.parseInt(trainNumber));
            pst.setString(3, classType);
            pst.setString(4, journeyDate);
            pst.setString(5, source);
            pst.setString(6, destination);

            pst.executeUpdate();

            int pnr = -1;

            try (Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery(
                         "SELECT last_insert_rowid()")) {

                if (rs.next()) {
                    pnr = rs.getInt(1);
                }
            }

            JOptionPane.showMessageDialog(frame,
                    "TICKET BOOKED SUCCESSFULLY!\n\n"
                    + "PNR Number: " + pnr
                    + "\nPassenger: " + passenger
                    + "\nTrain: " + trainName
                    + "\nTrain Number: " + trainNumber
                    + "\nClass: " + classType
                    + "\nDate: " + journeyDate
                    + "\nSource: " + source
                    + "\nDestination: " + destination);

            frame.dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame,
                    "Booking failed: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
