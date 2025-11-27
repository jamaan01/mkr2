package ad241.pinyazenko;

import javafx.geometry.Pos;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;


public class InputBlock extends VBox {
    public InputBlock(String title, Control control) {
        super(5);
        this.setAlignment(Pos.CENTER_LEFT);

        Label label = new Label(title);
        label.setStyle("-fx-text-fill: #2E7D32; -fx-font-weight: bold;");

        this.getChildren().addAll(label, control);
    }
}