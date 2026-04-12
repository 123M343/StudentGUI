package studentgui;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author matthewberkis
 */
public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
       URL fxml = Main.class.getResource("/studentgui/student-view.fxml");
        if (fxml == null) {
            throw new RuntimeException("Cannot find student-view.fxml");
        }

        FXMLLoader loader = new FXMLLoader(fxml);
        Scene scene = new Scene(loader.load(), 400, 300);
        stage.setScene(scene);
        stage.setTitle("Student GUI");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
