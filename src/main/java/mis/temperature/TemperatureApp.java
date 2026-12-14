package mis.temperature;

import java.util.Locale;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class TemperatureApp extends Application {
    private final TemperatureConverter converter = new TemperatureConverter();

    @Override
    public void start(Stage stage) {
        Label title = new Label("溫度轉換器");
        title.getStyleClass().add("title");

        RadioButton celsiusToFahrenheit = new RadioButton("攝氏 → 華氏");
        RadioButton fahrenheitToCelsius = new RadioButton("華氏 → 攝氏");
        ToggleGroup directionGroup = new ToggleGroup();
        celsiusToFahrenheit.setToggleGroup(directionGroup);
        fahrenheitToCelsius.setToggleGroup(directionGroup);
        celsiusToFahrenheit.setSelected(true);

        Label inputLabel = new Label("請輸入溫度：");
        TextField inputField = new TextField();
        inputField.setPromptText("例如：25");

        Button convertButton = new Button("換算");
        Label resultLabel = new Label("換算結果會顯示在這裡");
        resultLabel.getStyleClass().add("result");

        convertButton.setOnAction(event -> convertTemperature(
                inputField.getText(),
                celsiusToFahrenheit.isSelected(),
                resultLabel,
                stage));
        inputField.setOnAction(event -> convertButton.fire());

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(12);
        grid.setVgap(14);
        grid.setPadding(new Insets(24));
        grid.add(title, 0, 0, 2, 1);
        grid.add(celsiusToFahrenheit, 0, 1);
        grid.add(fahrenheitToCelsius, 1, 1);
        grid.add(inputLabel, 0, 2);
        grid.add(inputField, 1, 2);
        grid.add(convertButton, 0, 3, 2, 1);
        grid.add(resultLabel, 0, 4, 2, 1);

        Scene scene = new Scene(grid, 420, 260);
        scene.getStylesheets().add(
                getClass().getResource("/css/style.css").toExternalForm());
        stage.setTitle("溫度換算");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private void convertTemperature(
            String input,
            boolean convertCelsiusToFahrenheit,
            Label resultLabel,
            Stage stage) {
        final double value;
        try {
            value = Double.parseDouble(input.trim());
        } catch (NumberFormatException exception) {
            showInputError(stage, "請輸入有效的數字，例如 25 或 -10.5。");
            return;
        }

        if (!Double.isFinite(value)) {
            showInputError(stage, "溫度必須是有限數值。");
            return;
        }

        double result = convertCelsiusToFahrenheit
                ? converter.celsiusToFahrenheit(value)
                : converter.fahrenheitToCelsius(value);
        String fromUnit = convertCelsiusToFahrenheit ? "°C" : "°F";
        String toUnit = convertCelsiusToFahrenheit ? "°F" : "°C";
        resultLabel.setText(String.format(
                Locale.ROOT, "%.2f %s = %.2f %s", value, fromUnit, result, toUnit));
    }

    private void showInputError(Stage owner, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.initOwner(owner);
        alert.setTitle("輸入錯誤");
        alert.setHeaderText("無法換算");
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
