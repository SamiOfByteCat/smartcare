package app.controller;

import app.Main;
import app.model.Admin;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class AdminController {
    @FXML private TextArea usersArea;

    private Admin admin = new Admin();

    @FXML
    public void initialize() {
        usersArea.setText(admin.viewUsers(Main.users));
    }

    @FXML
    public void goBack(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Scene scene = new Scene(loader.load());

            // Add login-style.css here
            scene.getStylesheets().add(getClass().getResource("/css/login-style.css").toExternalForm());

            Stage stage = (Stage) usersArea.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
