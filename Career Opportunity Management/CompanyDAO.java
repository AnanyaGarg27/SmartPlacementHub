import java.sql.*;


public class CompanyDAO {

    // Add Company
    public void addCompany(Company company) {

        String sql = "INSERT INTO companies VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, company.getCompanyId());
            ps.setString(2, company.getCompanyName());
            ps.setString(3, company.getLocation());
            ps.setString(4, company.getIndustry());
            ps.setString(5, company.getEmail());

            ps.executeUpdate();

            System.out.println("Company added successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Display Companies
    public void displayCompanies() {

        String sql = "SELECT * FROM companies";

        try (Connection con = DatabaseConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println("Company ID: " +
                        rs.getInt("company_id"));

                System.out.println("Company Name: " +
                        rs.getString("company_name"));

                System.out.println("Location: " +
                        rs.getString("location"));

                System.out.println("Industry: " +
                        rs.getString("industry"));

                System.out.println("Email: " +
                        rs.getString("email"));

                System.out.println("-------------------");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    // Search Company By ID
public Company getCompanyById(int companyId) {

    String sql = "SELECT * FROM companies WHERE company_id = ?";

    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, companyId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Company(
                    rs.getInt("company_id"),
                    rs.getString("company_name"),
                    rs.getString("location"),
                    rs.getString("industry"),
                    rs.getString("email")
            );
        }

    } catch (SQLException e) {
        System.out.println(e.getMessage());
    }

    return null;
}
}