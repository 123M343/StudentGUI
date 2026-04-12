package studentgui;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField studentIdField;

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField scoreField;

    @FXML
    private Label statusLabel;

    @FXML
    private void handleSubmit() {
        try {
            String studentId = studentIdField.getText();
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            double score = Double.parseDouble(scoreField.getText());

            String grade;
            if (score >= 90) grade = "A";
            else if (score >= 80) grade = "B";
            else if (score >= 70) grade = "C";
            else if (score >= 60) grade = "D";
            else grade = "F";

            String url = "jdbc:mysql://localhost:3306/studentdb3";
            String user = "root";
            String password = "SuperBowl2001";

            Connection conn = DriverManager.getConnection(url, user, password);

            String sql = "INSERT INTO students (student_id, first_name, last_name, score, grade) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, studentId);
            pstmt.setString(2, firstName);
            pstmt.setString(3, lastName);
            pstmt.setDouble(4, score);
            pstmt.setString(5, grade);

            pstmt.executeUpdate();

            statusLabel.setText("✅ Student inserted!");

            conn.close();

        } catch (Exception e) {
            statusLabel.setText("❌ Error: " + e.getMessage());
        }
    }
}
