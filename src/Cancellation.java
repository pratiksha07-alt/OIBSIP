
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

public class Cancellation {

    private JFrame frame;
    private JTextField pnrField;
    private JTextArea detailsArea;
    private JButton fetchButton;
    private JButton cancelButton;

    public Cancellation() {

        frame = new JFrame("Ticket Cancellation");

        JLabel title = new JLabel("CANCEL TRAIN TICKET");
        JLabel pnrLabel = new JLabel("Enter PNR Number:");

        pnrField = new JTextField();

        detailsArea = new JTextArea();
        detailsArea.setEditable(false);

        fetchButton = new JButton("Fetch Details");
        cancelButton = new JButton("Confirm Cancellation");

        title.setBounds(130, 25, 250, 30);
        pnrLabel.setBounds(40, 80, 130, 25);
        pnrField.setBounds(180, 80, 180, 25);

        fetchButton.setBounds(140, 125, 150, 30);

        detailsArea.setBounds(40, 175, 360, 180);

        cancelButton.setBounds(110, 380, 220, 35);

        frame.add(title);
        frame.add(pnrLabel);
        frame.add(pnrField);
        frame.add(fetchButton);
        frame.add(detailsArea);
        frame.add(cancelButton);

        fetchButton.addActionListener(e -> fetchBooking());

        cancelButton.addActionListener(e -> cancelBooking());

        frame.setSize(460, 490);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }

    private void fetchBooking() {

        String pnr = pnrField.getText().trim();

        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(frame,
                    "Please enter PNR number!");
            return;
        }

        try {
            int pnrNumber = Integer.parseInt(pnr);

            String sql = "SELECT * FROM reservations WHERE pnr = ?";

            try (Connection con = Database.connect();
                 PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setInt(1, pnrNumber);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {

                    detailsArea.setText(
                            "PNR Number: " + rs.getInt("pnr")
                            + "\nPassenger Name: " + rs.getString("passenger_name")
                            + "\nTrain Number: " + rs.getInt("train_number")
                            + "\nClass: " + rs.getString("class_type")
                            + "\nJourney Date: " + rs.getString("journey_date")
                            + "\nSource: " + rs.getString("source")
                            + "\nDestination: " + rs.getString("destination")
                    );

                } else {

                    detailsArea.setText("");

                    JOptionPane.showMessageDialog(frame,
                            "No booking found with this PNR!");
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(frame,
                    "PNR must contain numbers only!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cancelBooking() {

        String pnr = pnrField.getText().trim();

        if (pnr.isEmpty() || detailsArea.getText().isEmpty()) {

            JOptionPane.showMessageDialog(frame,
                    "Please fetch booking details first!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                frame,
                "Are you sure you want to cancel this ticket?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM reservations WHERE pnr = ?";

        try (Connection con = Database.connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, Integer.parseInt(pnr));

            int result = pst.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(frame,
                        "Ticket Cancelled Successfully!");

                detailsArea.setText("");
                pnrField.setText("");

            } else {

                JOptionPane.showMessageDialog(frame,
                        "Booking not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
