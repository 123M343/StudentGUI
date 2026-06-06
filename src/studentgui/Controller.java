package studentgui;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class Controller {

    @FXML private TextField studentIdField;
    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private TextField scoreField;
    @FXML private Label statusLabel;

    @FXML private TableView<Student> studentTable;
    @FXML private TableColumn<Student, String> colId;
    @FXML private TableColumn<Student, String> colFirstName;
    @FXML private TableColumn<Student, String> colLastName;
    @FXML private TableColumn<Student, Double> colScore;
    @FXML private TableColumn<Student, String> colGrade;

    private static final String DB_URL  = "jdbc:mysql://localhost:3306/studentdb3";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "0000";

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        colFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        colLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        colScore.setCellValueFactory(new PropertyValueFactory<>("score"));
        colGrade.setCellValueFactory(new PropertyValueFactory<>("grade"));
        loadStudents();
    }

    @FXML
    private void handleSubmit() {
        try {
            String studentId = studentIdField.getText();
            String firstName = firstNameField.getText();
            String lastName  = lastNameField.getText();
            double score     = Double.parseDouble(scoreField.getText());

            String grade;
            if      (score >= 90) grade = "A";
            else if (score >= 80) grade = "B";
            else if (score >= 70) grade = "C";
            else if (score >= 60) grade = "D";
            else                  grade = "F";

            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
                String sql = "INSERT INTO students (student_id, first_name, last_name, score, grade) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, studentId);
                pstmt.setString(2, firstName);
                pstmt.setString(3, lastName);
                pstmt.setDouble(4, score);
                pstmt.setString(5, grade);
                pstmt.executeUpdate();
            }

            statusLabel.setText("Student inserted!");
            clearFields();
            loadStudents();

        } catch (NumberFormatException e) {
            statusLabel.setText("Error: Score must be a number.");
        } catch (SQLException e) {
            statusLabel.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void handleClear() {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            conn.createStatement().executeUpdate("DELETE FROM students");
            statusLabel.setText("All students cleared.");
            loadStudents();
        } catch (SQLException e) {
            statusLabel.setText("Error: " + e.getMessage());
        }
    }

    private void loadStudents() {
        ObservableList<Student> list = FXCollections.observableArrayList();
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM students")) {
            while (rs.next()) {
                list.add(new Student(
                    rs.getString("student_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getDouble("score"),
                    rs.getString("grade")
                ));
            }
        } catch (SQLException e) {
            statusLabel.setText("Could not load students: " + e.getMessage());
        }
        studentTable.setItems(list);
    }

    private void clearFields() {
        studentIdField.clear();
        firstNameField.clear();
        lastNameField.clear();
        scoreField.clear();
    }
}
