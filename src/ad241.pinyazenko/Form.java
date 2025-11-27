package ad241.pinyazenko;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
public class Form {

    public static VBox createForm() {
        VBox rootForm = new VBox(20);
        rootForm.setAlignment(Pos.CENTER);
        rootForm.setPadding(new Insets(20));



        Image image = new Image("file:D:\\Java\\mkr2\\src\\ad241.pinyazenko\\icon.png");
        ImageView iconView = new ImageView(image);
        iconView.setFitHeight(50);
        iconView.setPreserveRatio(true);

        HBox inputRow = new HBox(15);
        inputRow.setAlignment(Pos.CENTER);


        TextField ageField = new TextField();
        ageField.setPrefWidth(60);
        makeFieldNumericOnly(ageField);
        inputRow.getChildren().add(new InputBlock("Вік", ageField));

        TextField heightField = new TextField();
        heightField.setPrefWidth(60);
        makeFieldNumericOnly(heightField);
        inputRow.getChildren().add(new InputBlock("Зріст (см)", heightField));

        TextField weightField = new TextField();
        weightField.setPrefWidth(60);
        makeFieldNumericOnly(weightField);
        inputRow.getChildren().add(new InputBlock("Вага (кг)", weightField));

        ComboBox<String> genderBox = new ComboBox<>(FXCollections.observableArrayList("Чоловіча", "Жіноча"));
        genderBox.setPrefWidth(100);
        genderBox.getSelectionModel().select(0);
        inputRow.getChildren().add(new InputBlock("Стать", genderBox));

        ComboBox<String> activityBox = new ComboBox<>(FXCollections.observableArrayList("Мала", "Середня", "Висока"));
        activityBox.setPrefWidth(110);
        activityBox.getSelectionModel().select(0);
        inputRow.getChildren().add(new InputBlock("Активність", activityBox));

        ComboBox<String> goalBox = new ComboBox<>(FXCollections.observableArrayList("Схуднення", "Набір маси"));
        goalBox.setPrefWidth(110);
        inputRow.getChildren().add(new InputBlock("Ціль", goalBox));

        ResultPanel resultPanel = new ResultPanel();

        Button calcButton = new Button("Розрахувати");
        calcButton.setStyle("-fx-background-color: #2E7D32; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand;");
        calcButton.setPrefWidth(200);
        calcButton.setOnAction(event -> {
            String ageText = ageField.getText();
            String heightText = heightField.getText();
            String weightText = weightField.getText();

            if (ageText.isEmpty() || heightText.isEmpty() || weightText.isEmpty()) {
                showAlert("Помилка", "Будь ласка, заповніть всі поля!");
            }else {
                try {
                    int age = Integer.parseInt(ageText);
                    int height = Integer.parseInt(heightText);
                    double weight = Double.parseDouble(weightText);
                    String gender = genderBox.getValue();
                    String activity = activityBox.getValue();
                    String goal = goalBox.getValue();
                    double bmr = CalculatorLogic.calculateBMR(weight, height, age, gender);
                    double tdee = CalculatorLogic.calculateTDEE(bmr, activity);
                    double finalCalories = CalculatorLogic.calculateTarget(tdee, goal);

                    resultPanel.updateData(gender, age, height, weight, activity, goal, bmr, tdee, finalCalories);

                }catch (Exception e) {
                    showAlert("Помилка", "Невірні дані!");
                }
            }
        });


        rootForm.getChildren().addAll(iconView, inputRow, calcButton, resultPanel);
        return rootForm;
    }


    private static void makeFieldNumericOnly(TextField textField) {
        textField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*(\\.\\d*)?")) {
                textField.setText(oldValue);
            }
        });
    }

    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
