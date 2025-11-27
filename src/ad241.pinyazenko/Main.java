package ad241.pinyazenko;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Калькулятор калорій");

        VBox root = new VBox();

        root.getChildren().add(Header.createHeader());
        root.getChildren().add(Form.createForm());

        Scene scene = new Scene(root, 700, 900);
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
