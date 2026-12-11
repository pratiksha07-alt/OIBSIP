
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Database {

    private static final String URL = "jdbc:sqlite:reservation.db";

    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL);
        } catch (Exception e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
            return null;
        }
    }

    public static void createTables() {

        String users = "CREATE TABLE IF NOT EXISTS users ("
                + "username TEXT PRIMARY KEY, "
                + "password TEXT NOT NULL)";

        String trains = "CREATE TABLE IF NOT EXISTS trains ("
                + "train_number INTEGER PRIMARY KEY, "
                + "train_name TEXT NOT NULL, "
                + "source TEXT NOT NULL, "
                + "destination TEXT NOT NULL)";

        String reservations = "CREATE TABLE IF NOT EXISTS reservations ("
                + "pnr INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "passenger_name TEXT NOT NULL, "
                + "train_number INTEGER NOT NULL, "
                + "class_type TEXT NOT NULL, "
                + "journey_date TEXT NOT NULL, "
                + "source TEXT NOT NULL, "
                + "destination TEXT NOT NULL)";

        try (Connection con = connect();
             Statement stmt = con.createStatement()) {

            stmt.execute(users);
            stmt.execute(trains);
            stmt.execute(reservations);

            // Insert sample train records
            stmt.executeUpdate(
                "INSERT OR IGNORE INTO trains VALUES "
                + "(101, 'Deccan Express', 'Pune', 'Mumbai')"
            );

            stmt.executeUpdate(
                "INSERT OR IGNORE INTO trains VALUES "
                + "(102, 'Intercity Express', 'Mumbai', 'Pune')"
            );

            stmt.executeUpdate(
                "INSERT OR IGNORE INTO trains VALUES "
                + "(103, 'Sinhagad Express', 'Pune', 'Mumbai')"
            );
            
            // Insert demo login user
            stmt.executeUpdate(
            	"INSERT OR REPLACE INTO users VALUES ('admin', '1234')"
            );

            System.out.println("Database and tables created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
