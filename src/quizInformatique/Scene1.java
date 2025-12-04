package quizInformatique;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

public class Scene1 {

    private Scene scene;

    public Scene1(Main mainApp) throws Exception {

        Label title = new Label("Bienvenue dans le Quiz Informatique");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label emailLabel = new Label("Entrez votre adresse email :");

        TextField emailField = new TextField();
        emailField.setPromptText("exemple@mail.com");

        Button startButton = new Button("Commencer l'enquête");

        VBox root = new VBox(15, title, emailLabel, emailField, startButton);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 40px;");
        this.scene = new Scene(root, 500, 350);

        Runnable tryStart = () -> {
            String email = emailField.getText();

            if (!email.contains("@") || !email.contains(".")) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText("Adresse email invalide");
                alert.setContentText("Veuillez entrer une adresse correcte.");
                alert.show();
                return;
            }

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("scene2.fxml"));
                Parent rootScene2 = loader.load();

                Scene2Controller controller = loader.getController();
                controller.setDataToEdit(email);

                mainApp.setScene(new Scene(rootScene2));
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        startButton.setOnAction(e -> tryStart.run());

        emailField.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER) tryStart.run();
        });
    }

    public Scene getScene() {
        return scene;
    }
}
