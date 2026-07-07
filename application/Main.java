package application;

import connexion.SingletonConnection;
import util.NavigationManager;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            NavigationManager.setPrimaryStage(primaryStage);
            SingletonConnection.getConnection();
            NavigationManager.switchScene(
                "/view/LoginView.fxml",   
                "Authentification - Clinique Médicale"
            );
            primaryStage.setOnCloseRequest(event -> {
                Platform.exit();
                System.exit(0);
            });
        } catch (Exception e) {
            System.err.println("Erreur au démarrage : " + e.getMessage());
            e.printStackTrace();
            Platform.exit();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}