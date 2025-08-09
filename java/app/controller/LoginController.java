package app.controller;

import app.Main;
import app.model.Admin;
import app.model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    private Admin admin = new Admin();

    @FXML
    public void handleLogin(ActionEvent event) {
        String uname = usernameField.getText().trim();
        String pass = passwordField.getText().trim();

        for (User u : Main.users) {
            if (u.login(uname, pass)) {
                openDashboard(u);
                return;
            }
        }
        showAlert("Invalid credentials!");
    }

    @FXML
    public void goToSignUp(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/signup.fxml"));
            Scene scene = new Scene(loader.load());

            // signup CSS here
            scene.getStylesheets().add(getClass().getResource("/css/signup-style.css").toExternalForm());

            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    public void handleAdmin(ActionEvent event) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("Enter Admin Password:");
        dialog.setContentText("Password:");
        dialog.showAndWait().ifPresent(pass -> {
            if (pass.equals("admin123")) {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/admin.fxml"));
                    Scene scene = new Scene(loader.load());

                    // admin CSS
                    scene.getStylesheets().add(getClass().getResource("/css/admin-style.css").toExternalForm());

                    Stage stage = (Stage) usernameField.getScene().getWindow();
                    stage.setScene(scene);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                showAlert("Wrong admin password!");
            }
        });
    }


    private void openDashboard(User user) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/dashboard.fxml"));
            Scene scene = new Scene(loader.load());

            // dashboard-style.css
            scene.getStylesheets().add(getClass().getResource("/css/dashboard-style.css").toExternalForm());

            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(scene);

            DashboardController controller = loader.getController();
            controller.setUser(user);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message, ButtonType.OK);
        alert.show();
    }
}
