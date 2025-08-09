package app.model;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.time.LocalTime;

public class MedicineReminder extends Thread {
    private User user;
    private boolean running = true;

    public MedicineReminder(User user) {
        this.user = user;
    }

    @Override
    public void run() {
        try {
            while (running) {
                LocalTime now = LocalTime.now();

                for (Medicine med : user.medicines) {
                    if (now.getHour() == med.getTime().getHour() &&
                            now.getMinute() == med.getTime().getMinute()) {

                        // Show custom SmartCare popup
                        showCustomReminder("💊 Time to take: " + med.getName());

                        Thread.sleep(60 * 1000); // avoid multiple popups in same minute
                    }
                }

                Thread.sleep(10 * 1000); // check every 10 seconds
            }
        } catch (InterruptedException ignored) {}
    }

    /**
     * Stops the reminder thread.
     */
    public void stopReminder() {
        running = false;
        this.interrupt();
    }

    /**
     * Shows a custom SmartCare-style popup instead of default Alert.
     */
    private void showCustomReminder(String message) {
        Platform.runLater(() -> {
            Stage popup = new Stage();
            popup.initModality(Modality.APPLICATION_MODAL);
            popup.setTitle("Medicine Reminder");

            // Main container
            VBox layout = new VBox(15);
            layout.setStyle("-fx-background-color: linear-gradient(to bottom right, #141414, #2e2e2e);"
                    + "-fx-padding: 20; -fx-border-radius: 10; -fx-background-radius: 10;");

            // Title label
            Label title = new Label("Medicine Reminder");
            title.setStyle("-fx-text-fill: #4a90e2; -fx-font-size: 18; -fx-font-weight: bold;");

            // Medicine info label
            Label medLabel = new Label(message);
            medLabel.setStyle("-fx-text-fill: white; -fx-font-size: 16;");

            // OK button
            Button okButton = new Button("OK");
            okButton.setStyle("-fx-background-color: #4a90e2; -fx-text-fill: white; "
                    + "-fx-font-size: 14; -fx-padding: 5 20 5 20; -fx-background-radius: 5;");
            okButton.setOnAction(e -> popup.close());

            layout.getChildren().addAll(title, medLabel, okButton);
            layout.setAlignment(Pos.CENTER);

            Scene scene = new Scene(layout, 350, 180);
            popup.setScene(scene);
            popup.showAndWait();
        });
    }
}
