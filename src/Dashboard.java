
import javax.swing.*;

public class Dashboard {

    public Dashboard() {

        JFrame frame = new JFrame("Online Reservation System");

        JLabel title = new JLabel("RAILWAY RESERVATION SYSTEM");
        JButton reservationButton = new JButton("Book Reservation");
        JButton cancellationButton = new JButton("Cancel Reservation");
        JButton logoutButton = new JButton("Logout");

        title.setBounds(65, 30, 300, 30);
        reservationButton.setBounds(100, 90, 200, 40);
        cancellationButton.setBounds(100, 150, 200, 40);
        logoutButton.setBounds(140, 215, 120, 35);

        frame.add(title);
        frame.add(reservationButton);
        frame.add(cancellationButton);
        frame.add(logoutButton);

        reservationButton.addActionListener(e -> {
            new Reservation();
        });

        cancellationButton.addActionListener(e -> {
            new Cancellation();
        });

        logoutButton.addActionListener(e -> {
            frame.dispose();
            new Login();
        });

        frame.setSize(420, 320);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
