
import java.sql.*;
import java.util.ArrayList;

public class RecruitmentManager {

    // INSERT RECRUITMENT DRIVE
    public void addRecruitmentDrive(RecruitmentDrive drive) {

        String sql = "INSERT INTO recruitment_drive " +
            "(drive_id, company_name, job_role, drive_date) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, drive.getDriveId());
            ps.setString(2, drive.getCompanyName());
            ps.setString(3, drive.getJobRole());
            ps.setString(4, drive.getDriveDate());

            if (ps.executeUpdate() > 0) {
                System.out.println(
                    "Recruitment Drive Added Successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Drive Error: " + e.getMessage());
        }
    }

    // SELECT ALL RECRUITMENT DRIVES
    public ArrayList<RecruitmentDrive> getAllDrives() {

        ArrayList<RecruitmentDrive> drives = new ArrayList<>();

        String sql = "SELECT * FROM recruitment_drive";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                RecruitmentDrive drive = new RecruitmentDrive(
                    rs.getInt("drive_id"),
                    rs.getString("company_name"),
                    rs.getString("job_role"),
                    rs.getString("drive_date")
                );

                drives.add(drive);
            }

        } catch (SQLException e) {
            System.out.println("Drive Error: " + e.getMessage());
        }

        return drives;
    }

    // DISPLAY ALL RECRUITMENT DRIVES
    public void displayAllDrives() {

        ArrayList<RecruitmentDrive> drives = getAllDrives();

        if (drives.isEmpty()) {
            System.out.println("No recruitment drives found.");
            return;
        }

        for (RecruitmentDrive drive : drives) {
            drive.displayDrive();
            System.out.println("--------------------");
        }
    }
}
