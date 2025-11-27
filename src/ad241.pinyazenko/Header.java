package ad241.pinyazenko;

import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class Header {
    public static HBox createHeader() {
        HBox header = new HBox();
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(20));
        header.setStyle("-fx-background-color: #5cb85c;");

        Text headerTitle = new Text("Calorie calculator");
        headerTitle.setFill(Color.WHITE);
        headerTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        header.getChildren().addAll(headerTitle);
        return header;
    }
}
