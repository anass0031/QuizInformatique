package quizInformatique;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import java.util.List;

public class Scene2Controller {

    @FXML private Label emailLabel;
    @FXML public TextField q1, q2, q3, q4, q5, q6, q7, q8, q9, q10;
    @FXML private Button submitButton;

    private String email;

    public void setDataToEdit(String email) {
        this.email = email;
        emailLabel.setText("Email : " + email);
    }

    @FXML
    public void initialize() {

        submitButton.setOnAction(e -> {

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setHeaderText("Confirmer la soumission ?");
            confirm.setContentText("Voulez-vous vraiment soumettre les réponses ?");
            var result = confirm.showAndWait();

            if (result.isEmpty() || result.get() != ButtonType.OK)
                return;

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("scene3.fxml"));
                Parent root = loader.load();

                Scene3Controller controller = loader.getController();

                controller.setSummary(
                        email,
                        List.of(
                                q1.getText(), q2.getText(), q3.getText(), q4.getText(),
                                q5.getText(), q6.getText(), q7.getText(), q8.getText(),
                                q9.getText(), q10.getText()
                        )
                );

                submitButton.getScene().setRoot(root);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }
}

