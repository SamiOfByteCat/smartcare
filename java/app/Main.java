package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import app.model.DataStore;
import app.model.User;

import java.util.List;

public class Main extends Application {
    public static List<User> users;

    /*@Override
    public void start(Stage primaryStage) throws Exception {
        users = DataStore.loadUsers();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
        Scene scene = new Scene(loader.load());
        primaryStage.setTitle("SmartCare Health Tracker");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }*/

    @Override
    public void start(Stage primaryStage) throws Exception {
        users = DataStore.loadUsers();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
        Scene scene = new Scene(loader.load());

        // loads CSS stylesheet
        scene.getStylesheets().add(getClass().getResource("/css/login-style.css").toExternalForm());

        primaryStage.setTitle("SmartCare v1.3");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }


    @Override
    public void stop() {
        DataStore.saveUsers(users); // Save before exit
    }

    public static void main(String[] args) {
        launch(args);
    }
}
