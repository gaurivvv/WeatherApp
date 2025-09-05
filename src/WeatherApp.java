import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class WeatherApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1️⃣ Create UI elements
        TextField cityInput = new TextField();
        cityInput.setPromptText("Enter city");

        Button fetchBtn = new Button("Get Weather");
        Label result = new Label();

        // 2️⃣ Add this inside the start() method: Button action
        fetchBtn.setOnAction(e -> {
            String city = cityInput.getText();
            String weather = WeatherService.getWeather(city);
            result.setText(weather);
        });

        // 3️⃣ Layout
        VBox root = new VBox(10, cityInput, fetchBtn, result);
        Scene scene = new Scene(root, 300, 200);
        primaryStage.setTitle("Weather App");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
