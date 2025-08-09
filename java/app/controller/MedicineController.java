package app.controller;

import app.Main;
import app.model.User;
import app.model.DataStore;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalTime;

public class MedicineController {
    @FXML private TextField medicineNameField;
    @FXML private TextField medicineTimeField;

    private User user;

    public void setUser(User user) {
        this.user = user;
    }

    @FXML
    public void handleSave() {
        String name = medicineNameField.getText().trim();
        String timeText = medicineTimeField.getText().trim();

        if (name.isEmpty() || timeText.isEmpty()) {
            showAlert("All fields are required!");
            return;
        }

        try {
            LocalTime time = LocalTime.parse(timeText);
            user.addMedicine(name, time);
            DataStore.saveUsers(Main.users);
            showAlert("Medicine saved successfully!");
        } catch (Exception e) {
            showAlert("Invalid time format! Use HH:MM (24-hour).");
        }
    }

    @FXML
    public void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/dashboard.fxml"));
            Scene scene = new Scene(loader.load());
            scene.getStylesheets().add(getClass().getResource("/css/dashboard-style.css").toExternalForm());

            DashboardController controller = loader.getController();
            controller.setUser(user);

            Stage stage = (Stage) medicineNameField.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        alert.show();
    }
}
