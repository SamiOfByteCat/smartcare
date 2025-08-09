package app.controller;

import app.Main;
import app.model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class SignupController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField healthInfoField;

    @FXML
    public void handleSignup(ActionEvent event) {
        String uname = usernameField.getText().trim();
        String pass = passwordField.getText().trim();
        String info = healthInfoField.getText().trim();

        if (uname.isEmpty() || pass.isEmpty() || info.isEmpty()) {
            showAlert("All fields are required!");
            return;
        }

        for (User u : Main.users) {
            if (u.username.equals(uname)) {
                showAlert("Username already exists!");
                return;
            }
        }

        Main.users.add(new User(uname, pass, info));
        showAlert("Account created successfully!");

        goBack(event);
    }

    @FXML
    public void goBack(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Scene scene = new Scene(loader.load());
            scene.getStylesheets().add(getClass().getResource("/css/login-style.css").toExternalForm());

            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK);
        alert.show();
    }
}
