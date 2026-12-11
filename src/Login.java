
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;

public class Login {

    public static boolean validateLogin(String username, String password) {

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection con = Database.connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Online Reservation System");

        JLabel title = new JLabel("RAILWAY RESERVATION SYSTEM");
        JLabel userLabel = new JLabel("Username:");
        JLabel passLabel = new JLabel("Password:");

        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();

        JButton loginButton = new JButton("Login");

        title.setBounds(65, 30, 300, 30);
        userLabel.setBounds(50, 90, 100, 25);
        userField.setBounds(150, 90, 180, 25);
        passLabel.setBounds(50, 135, 100, 25);
        passField.setBounds(150, 135, 180, 25);
        loginButton.setBounds(135, 190, 110, 35);

        frame.add(title);
        frame.add(userLabel);
        frame.add(userField);
        frame.add(passLabel);
        frame.add(passField);
        frame.add(loginButton);

        loginButton.addActionListener(e -> {

            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter username and password!");
            } else if (validateLogin(username, password)) {
                JOptionPane.showMessageDialog(frame,
                        "Login Successful!");

                frame.dispose();
                new Dashboard();
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Invalid Username or Password!");
            }
        });

        frame.setSize(420, 300);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
