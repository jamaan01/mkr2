package ad241.pinyazenko;

import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import java.io.File;
import javafx.stage.FileChooser;

public class ResultPanel extends VBox {

    private Label genderVal, ageVal, heightVal, weightVal, actVal, goalVal;
    private Label bmrVal, tdeeVal;
    private Label finalResultLabel;
    private PieChart chart;


    private TableView<HistoryDB> historyTable;
    private ObservableList<HistoryDB> historyData;

    public ResultPanel() {
        super(20);
        this.setAlignment(Pos.CENTER);
        this.setPadding(new javafx.geometry.Insets(20));

        this.setVisible(false);
        this.managedProperty().bind(this.visibleProperty());


        HBox topSection = new HBox(30);
        topSection.setAlignment(Pos.CENTER);

        VBox reportBox = new VBox(10);
        reportBox.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Результати розрахунку:");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        title.setStyle("-fx-text-fill: #2E7D32;");

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(8);


        genderVal = addRow(grid, 0, "Стать:");
        ageVal = addRow(grid, 1, "Вік:");
        heightVal = addRow(grid, 2, "Зріст:");
        weightVal = addRow(grid, 3, "Вага:");
        actVal = addRow(grid, 4, "Активність:");
        goalVal = addRow(grid, 5, "Мета:");
        grid.add(new Label("-----------------------"), 0, 6, 2, 1);
        bmrVal = addRow(grid, 7, "BMR:");
        tdeeVal = addRow(grid, 8, "TDEE:");
        grid.add(new Label("-----------------------"), 0, 9, 2, 1);

        Label resultTitle = new Label("ВАША ЦІЛЬ:");
        resultTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        grid.add(resultTitle, 0, 10);
        finalResultLabel = new Label("0 ккал");
        finalResultLabel.setStyle("-fx-text-fill: #2E7D32; -fx-font-weight: bold; -fx-font-size: 18px;");
        grid.add(finalResultLabel, 1, 10);

        reportBox.getChildren().addAll(title, grid);

        chart = new PieChart();
        chart.setTitle("Баланс БЖВ");
        chart.setLabelsVisible(false);
        chart.setLegendVisible(true);
        chart.setPrefSize(250, 250);

        topSection.getChildren().addAll(reportBox, chart);


        Label historyLabel = new Label("Історія розрахунків:");
        historyLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        historyLabel.setPadding(new javafx.geometry.Insets(10, 0, 5, 0));

        historyTable = new TableView<>();
        historyData = FXCollections.observableArrayList();
        historyTable.setItems(historyData);
        historyTable.setPrefHeight(200);
        historyTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);


        TableColumn<HistoryDB, String> colGender = new TableColumn<>("Стать");
        colGender.setCellValueFactory(new PropertyValueFactory<>("gender"));

        TableColumn<HistoryDB, Integer> colAge = new TableColumn<>("Вік");
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));

        TableColumn<HistoryDB, Double> colWeight = new TableColumn<>("Вага");
        colWeight.setCellValueFactory(new PropertyValueFactory<>("weight"));

        TableColumn<HistoryDB, Double> colHeight = new TableColumn<>("Зріст");
        colHeight.setCellValueFactory(new PropertyValueFactory<>("height"));

        TableColumn<HistoryDB, String> colActivity = new TableColumn<>("Активність");
        colActivity.setCellValueFactory(new PropertyValueFactory<>("activity"));

        TableColumn<HistoryDB, String> colGoal = new TableColumn<>("Мета");
        colGoal.setCellValueFactory(new PropertyValueFactory<>("goal"));

        TableColumn<HistoryDB, Double> colResult = new TableColumn<>("Ккал");
        colResult.setCellValueFactory(new PropertyValueFactory<>("result"));
        colResult.setStyle("-fx-font-weight: bold; -fx-text-fill: #2E7D32;");

        historyTable.getColumns().addAll(colGender, colAge, colWeight, colHeight, colActivity, colGoal, colResult);

        Button saveButton = new Button("Зберегти звіт у файл");
        saveButton.setStyle("-fx-background-color: #5cb85c; -fx-text-fill: white; -fx-cursor: hand;");
        saveButton.setPrefWidth(200);

        saveButton.setOnAction(event -> {
            if (historyData.isEmpty()) {
                showAlert("Увага", "Таблиця пуста, нічого зберігати!");
                return;
            }

            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Виберіть місце для збереження звіту");

            FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Текстові файли (*.txt)", "*.txt");
            fileChooser.getExtensionFilters().add(extFilter);
            fileChooser.setInitialFileName("звіт_калорій.txt");

            File file = fileChooser.showSaveDialog(this.getScene().getWindow());

            if (file != null) {
                HistoryDB.saveToFile(historyData, file);
                showAlert("Успіх", "Звіт успішно збережено у: " + file.getAbsolutePath());
            }
        });
        this.getChildren().addAll(topSection, historyLabel, historyTable, saveButton);
    }




    public void updateData(String gender, int age, int height, double weight,
                           String activity, String goal,
                           double bmr, double tdee, double finalCalories) {

        genderVal.setText(gender);
        ageVal.setText(age + " років");
        heightVal.setText(height + " см");
        weightVal.setText(weight + " кг");
        actVal.setText(activity);
        goalVal.setText(goal);

        bmrVal.setText(String.format("%.0f", bmr));
        tdeeVal.setText(String.format("%.0f", tdee));
        finalResultLabel.setText(String.format("%.0f ккал", finalCalories));

        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList(
                new PieChart.Data("Білки", finalCalories * 0.30),
                new PieChart.Data("Жири", finalCalories * 0.25),
                new PieChart.Data("Вуглеводи", finalCalories * 0.45)
        );
        chart.setData(pieData);

        HistoryDB newRecord = new HistoryDB(gender, age, weight, height, activity, goal, finalCalories);
        historyData.add(newRecord);

        this.setVisible(true);
    }

    private Label addRow(GridPane grid, int row, String title) {
        Label t = new Label(title);
        t.setStyle("-fx-text-fill: gray;");
        grid.add(t, 0, row);
        Label val = new Label("-");
        val.setStyle("-fx-font-weight: bold;");
        grid.add(val, 1, row);
        return val;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}


