import java.sql.*;

public class Main {
    public static void main(String[] args) throws Exception {
        // 1. Connect to MySQL
        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "root"
        );
        Statement stmt = conn.createStatement();

        // 2. CREATE (Insert 5 entries)
        stmt.executeUpdate("INSERT INTO students (name, age) VALUES ('Aarav', 20)");
        stmt.executeUpdate("INSERT INTO students (name, age) VALUES ('Priya', 21)");
        stmt.executeUpdate("INSERT INTO students (name, age) VALUES ('Rohan', 19)");
        stmt.executeUpdate("INSERT INTO students (name, age) VALUES ('Sneha', 22)");
        stmt.executeUpdate("INSERT INTO students (name, age) VALUES ('Kabir', 20)");
        System.out.println("5 records inserted.\n");

        // 3. UPDATE (Modify 2 records)
        stmt.executeUpdate("UPDATE students SET age = 23 WHERE name = 'Aarav'");
        stmt.executeUpdate("UPDATE students SET age = 20 WHERE name = 'Rohan'");
        System.out.println("2 records updated.\n");

        // 4. DELETE (Remove 2 records)
        stmt.executeUpdate("DELETE FROM students WHERE name = 'Sneha'");
        stmt.executeUpdate("DELETE FROM students WHERE name = 'Kabir'");
        System.out.println("2 records deleted.\n");

        // 5. READ (Show final table)
        System.out.println("=== FINAL STUDENTS TABLE ===");
        System.out.println("ID\tName\tAge");
        System.out.println("------------------------");
        ResultSet rs = stmt.executeQuery("SELECT * FROM students");
        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + "\t" + rs.getString("name") + "\t" + rs.getInt("age")
            );
        }

        // 6. Close connection
        conn.close();
    }
}
