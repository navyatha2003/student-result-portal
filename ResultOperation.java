import java.sql.*;

public class ResultOperation {

    public void viewResults() {
        String query = "SELECT * FROM results";
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("--------------------------------------------------");
            System.out.printf("%-10s %-20s %-15s %-10s%n", "Roll No", "Name", "Subject", "Marks");
            System.out.println("--------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-10s %-20s %-15s %-10d%n",
                        rs.getString("roll_no"),
                        rs.getString("name"),
                        rs.getString("subject"),
                        rs.getInt("marks"));
            }
            System.out.println("--------------------------------------------------");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertResult(String rollNo, String name, String subject, int marks) {
        String query = "INSERT INTO results (roll_no, name, subject, marks) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, rollNo);
            ps.setString(2, name);
            ps.setString(3, subject);
            ps.setInt(4, marks);
            ps.executeUpdate();
            System.out.println("✅ Result inserted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateMarks(String rollNo, int newMarks) {
        String query = "UPDATE results SET marks=? WHERE roll_no=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, newMarks);
            ps.setString(2, rollNo);
            ps.executeUpdate();
            System.out.println("✅ Marks updated successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteResult(String rollNo) {
        String query = "DELETE FROM results WHERE roll_no=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, rollNo);
            ps.executeUpdate();
            System.out.println("🗑️ Result deleted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
