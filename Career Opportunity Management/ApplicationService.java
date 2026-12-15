import java.sql.*;

public class ApplicationService {

    // Submit Application
    public void submitApplication(Application application) {

        String sql = "INSERT INTO applications " +
                "(application_id, student_id, job_id, application_date, status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, application.getApplicationId());
            ps.setInt(2, application.getStudentId());
            ps.setInt(3, application.getJobId());
            ps.setString(4, application.getApplicationDate());
            ps.setString(5, application.getStatus());

            ps.executeUpdate();

            System.out.println("Application submitted successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Update Application Status
    public void updateApplicationStatus(int applicationId,String newStatus) {

        String sql = "UPDATE applications SET status = ? " +
                "WHERE application_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newStatus);
            ps.setInt(2, applicationId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Application status updated!");
            } else {
                System.out.println("Application not found!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Display Applications
    public void displayApplications() {

        String sql = "SELECT * FROM applications";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println("Application ID: " +
                        rs.getInt("application_id"));

                System.out.println("Student ID: " +
                        rs.getInt("student_id"));

                System.out.println("Job ID: " +
                        rs.getInt("job_id"));

                System.out.println("Application Date: " +
                        rs.getString("application_date"));

                System.out.println("Status: " +
                        rs.getString("status"));

                System.out.println("-------------------------");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}