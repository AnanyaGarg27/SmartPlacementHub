import java.sql.*;

public class JobPostingDAO {

    // Add Job Posting
    public void addJobPosting(JobPosting job) {

        String sql = "INSERT INTO job_postings VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, job.getJobId());
            ps.setInt(2, job.getCompanyId());
            ps.setString(3, job.getJobRole());
            ps.setDouble(4, job.getSalary());
            ps.setString(5, job.getJobDescription());
            ps.setString(6, job.getDeadline());

            ps.executeUpdate();

            System.out.println("Job posting added successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Display Job Postings
    public void displayJobPostings() {

        String sql = "SELECT * FROM job_postings";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println("Job ID: " +
                        rs.getInt("job_id"));

                System.out.println("Company ID: " +
                        rs.getInt("company_id"));

                System.out.println("Job Role: " +
                        rs.getString("job_role"));

                System.out.println("Salary: " +
                        rs.getDouble("salary"));

                System.out.println("Description: " +
                        rs.getString("job_description"));

                System.out.println("Deadline: " +
                        rs.getString("deadline"));

                System.out.println("-------------------");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Search Job By ID
    public JobPosting getJobById(int jobId) {

        String sql = "SELECT * FROM job_postings WHERE job_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, jobId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new JobPosting(
                        rs.getInt("job_id"),
                        rs.getInt("company_id"),
                        rs.getString("job_role"),
                        rs.getDouble("salary"),
                        rs.getString("job_description"),
                        rs.getString("deadline")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }
}