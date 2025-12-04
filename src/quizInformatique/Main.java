package quizInformatique;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private Stage stage;

    @Override
    public void start(Stage primaryStage) throws Exception {
        this.stage = primaryStage;

        Scene1 scene1 = new Scene1(this);

        primaryStage.setTitle("Quiz Informatique");
        primaryStage.setScene(scene1.getScene());
        primaryStage.show();
    }

    public void setScene(Scene s) {
        stage.setScene(s);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
