package app.controller;

import app.Main;
import app.model.User;
import app.model.WaterReminder;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import app.model.MedicineReminder;


public class DashboardController {
    @FXML private Label welcomeLabel;
    @FXML private TextArea outputArea;

    private User user;
    private WaterReminder reminder;
    private MedicineReminder medicineReminder;


    public void setUser(User user) {
        this.user = user;
        welcomeLabel.setText("SmartCare");
        outputArea.setText("Welcome, " + user.username + "! \n\n");


        reminder = new WaterReminder(user);
        reminder.start();

        medicineReminder = new MedicineReminder(user);
        medicineReminder.start();

    }

    @FXML
    public void logWater(ActionEvent event) {
        user.drinkWater();
        outputArea.appendText("💧 Water intake logged.\n");
    }

    @FXML
    public void startSleep(ActionEvent event) {
        user.startSleep();
        outputArea.appendText("😴 Sleep started.\n");
    }

    @FXML
    public void endSleep(ActionEvent event) {
        String msg = user.endSleep();
        outputArea.appendText(msg + "\n");
    }

    @FXML
    public void viewWaterLog(ActionEvent event) {
        outputArea.appendText("📜 Water Log:\n" + user.getWaterLogs() + "\n");
    }

    @FXML
    public void logout(ActionEvent event) {
        reminder.stopReminder();

        if (medicineReminder != null) medicineReminder.stopReminder();

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Scene scene = new Scene(loader.load());

            // Add login-style.css here
            scene.getStylesheets().add(getClass().getResource("/css/login-style.css").toExternalForm());

            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    public void manageMedicines(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/medicine.fxml"));
            Scene scene = new Scene(loader.load());
            scene.getStylesheets().add(getClass().getResource("/css/dashboard-style.css").toExternalForm());

            MedicineController controller = loader.getController();
            controller.setUser(user); // Pass the logged-in user

            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
