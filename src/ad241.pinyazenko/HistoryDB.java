package ad241.pinyazenko;

import javafx.collections.ObservableList;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HistoryDB {
    private String gender;
    private int age;
    private double weight;
    private double height;
    private String activity;
    private String goal;
    private double result;

    public HistoryDB(String gender, int age, double weight, double height, String activity, String goal, double result) {
        this.gender = gender;
        this.age = age;
        this.weight = weight;
        this.height = height;
        this.activity = activity;
        this.goal = goal;
        this.result = result;
    }

    public String getGender() { return gender; }
    public int getAge() { return age; }
    public double getWeight() { return weight; }
    public double getHeight() { return height; }
    public String getActivity() { return activity; }
    public String getGoal() { return goal; }
    public double getResult() { return result; }

    public static void saveToFile(ObservableList<HistoryDB> history, File file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            writer.write("=== ЗВІТ СПОРТИВНОГО КАЛЬКУЛЯТОРА ===\n");
            writer.write("Дата формування: " + date + "\n");
            writer.write("--------------------------------------------------\n\n");

            int counter = 1;
            for (HistoryDB record : history) {
                writer.write(String.format("--- Запис №%d ---\n", counter++));
                writer.write("   Мета: " + record.getGoal() + "\n");
                writer.write("   Стать/Вік: " + record.getGender() + ", " + record.getAge() + " років\n");
                writer.write("   Вага/Зріст: " + String.format("%.1f", record.getWeight()) + " кг / " + String.format("%.0f", record.getHeight()) + " см\n");
                writer.write("   Активність: " + record.getActivity() + "\n");
                writer.write("   >>> ЦІЛЬОВІ ККАЛ: " + String.format("%.0f", record.getResult()) + " ккал\n");
                writer.write("-----------------------------------\n");
            }
            System.out.println("Успіх! Дані збережено у файл: " + file.getAbsolutePath());

        } catch (IOException e) {
            System.err.println("Помилка при збереженні файлу: " + e.getMessage());
        }
    }

}
