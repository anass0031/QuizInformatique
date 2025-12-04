package quizInformatique;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.List;

public class Scene3Controller {

    @FXML private Label emailLabel;
    @FXML private VBox answersBox;
    @FXML private Button editButton, quitButton;

    private String email;
    private List<String> answers;

    public void setSummary(String email, List<String> answers) {
        this.email = email;
        this.answers = answers;

        emailLabel.setText("Email : " + email);

        answersBox.getChildren().clear();

        for (int i = 0; i < answers.size(); i++) {
            answersBox.getChildren().add(
                    new Label((i + 1) + ". " + answers.get(i))
            );
        }

        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setHeaderText("Données enregistrées !");
        info.setContentText("Votre résumé est affiché.");
        info.show();
    }

    @FXML
    public void initialize() {

        editButton.setOnAction(e -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("scene2.fxml"));
                Parent root = loader.load();

                Scene2Controller controller = loader.getController();
                controller.setDataToEdit(email);

                // Pré-remplir les réponses
                controller.q1.setText(answers.get(0));
                controller.q2.setText(answers.get(1));
                controller.q3.setText(answers.get(2));
                controller.q4.setText(answers.get(3));
                controller.q5.setText(answers.get(4));
                controller.q6.setText(answers.get(5));
                controller.q7.setText(answers.get(6));
                controller.q8.setText(answers.get(7));
                controller.q9.setText(answers.get(8));
                controller.q10.setText(answers.get(9));

                editButton.getScene().setRoot(root);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        quitButton.setOnAction(e -> System.exit(0));
    }
}

