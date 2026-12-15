
import java.sql.*;
import java.util.ArrayList;

public class InterviewManager {

    // INSERT INTERVIEW ROUND
    public void addInterviewRound(InterviewRound round) {

        String sql = "INSERT INTO interview_round " +
            "(round_id, company_name, round_name) VALUES (?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, round.getRoundId());
            ps.setString(2, round.getCompanyName());
            ps.setString(3, round.getRoundName());

            if (ps.executeUpdate() > 0) {
                System.out.println(
                    "Interview Round Added Successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Interview Error: " + e.getMessage());
        }
    }

    // INSERT INTERVIEW EXPERIENCE
    public void addInterviewExperience(
            InterviewExperience experience) {

        String sql = "INSERT INTO interview_experience " +
            "(experience_id, student_id, drive_id, feedback, result) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, experience.getExperienceId());
            ps.setInt(2, experience.getStudentId());
            ps.setInt(3, experience.getDriveId());
            ps.setString(4, experience.getFeedback());
            ps.setString(5, experience.getResult());

            if (ps.executeUpdate() > 0) {
                System.out.println(
                    "Interview Experience Added Successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Interview Error: " + e.getMessage());
        }
    }

    // SELECT ALL INTERVIEW EXPERIENCES
    public ArrayList<InterviewExperience> getAllExperiences() {

        ArrayList<InterviewExperience> experiences =
                new ArrayList<>();

        String sql = "SELECT * FROM interview_experience";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                InterviewExperience experience =
                    new InterviewExperience(
                        rs.getInt("experience_id"),
                        rs.getInt("student_id"),
                        rs.getInt("drive_id"),
                        rs.getString("feedback"),
                        rs.getString("result")
                    );

                experiences.add(experience);
            }

        } catch (SQLException e) {
            System.out.println("Interview Error: " + e.getMessage());
        }

        return experiences;
    }

    // SELECT ALL INTERVIEW ROUNDS
    public ArrayList<InterviewRound> getAllRounds() {

        ArrayList<InterviewRound> rounds = new ArrayList<>();

        String sql = "SELECT * FROM interview_round";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                InterviewRound round = new InterviewRound(
                    rs.getInt("round_id"),
                    rs.getString("company_name"),
                    rs.getString("round_name")
                );

                rounds.add(round);
            }

        } catch (SQLException e) {
            System.out.println("Interview Error: " + e.getMessage());
        }

        return rounds;
    }

    // DISPLAY ALL INTERVIEW ROUNDS
    public void displayAllRounds() {

        ArrayList<InterviewRound> rounds = getAllRounds();

        if (rounds.isEmpty()) {
            System.out.println("No interview rounds found.");
            return;
        }

        for (InterviewRound round : rounds) {
            round.displayRound();
            System.out.println("----------------------");
        }
    }

    // DISPLAY ALL INTERVIEW EXPERIENCES
    public void displayAllExperiences() {

        ArrayList<InterviewExperience> experiences =
                getAllExperiences();

        if (experiences.isEmpty()) {
            System.out.println("No interview experiences found.");
            return;
        }

        for (InterviewExperience experience : experiences) {
            experience.displayExperience();
            System.out.println("----------------------");
        }
    }
}
