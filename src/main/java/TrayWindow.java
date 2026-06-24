import com.google.gson.Gson;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.awt.*;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Map;

public class TrayWindow {
    private static Stage mainStage;

    private static TrayWindowController controller;

    private static final KeyFrame keyFrame = new KeyFrame(Duration.seconds(5), _ -> hide());
    private static Timeline timeline;

    public static void createTrayWindow(String path) throws IOException {
        if (path == null) {
            Logger.error("Path can't be null");
            throw new IllegalArgumentException("Path can't be null");
        }

        // Window that is hidden from taskbar
        Stage dummyStage = new Stage();
        dummyStage.initStyle(StageStyle.UTILITY);
        dummyStage.setOpacity(0);
        dummyStage.show();

        // Main window
        mainStage = new Stage();
        mainStage.initOwner(dummyStage);
        mainStage.initStyle(StageStyle.TRANSPARENT);

        // UI loading
        FXMLLoader loader = new FXMLLoader(Main.class.getResource(path));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        scene.setFill(Color.TRANSPARENT);
        mainStage.setScene(scene);

        controller = loader.getController();
    }

    private static void setWindowPosition() {
        double width = mainStage.getWidth();
        double height = mainStage.getHeight();

        Rectangle screenBounds = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        mainStage.setX(screenBounds.width - width - 10);
        mainStage.setY(screenBounds.height - height - 10);
    }

    public static void updateMessage(String json) {
        Map<?, ?> values = new Gson().fromJson(json, Map.class);
        String text = String.valueOf(values.get("text"));

        String imageCoded = String.valueOf(values.get("image"));
        Image image;
        if (imageCoded != null && !imageCoded.isEmpty()) {
            byte[] imageBytes = Base64.getDecoder().decode(imageCoded);
            ByteArrayInputStream bais = new ByteArrayInputStream(imageBytes);
            image = new Image(bais);
        } else {
            image = null;
        }

        Platform.runLater(() -> {
            controller.changeText(text);
            controller.changeImage(image);
            mainStage.sizeToScene();
            show();
            setWindowPosition();
        });

        if (timeline != null) {
            timeline.stop();
        }
        timeline = new Timeline(keyFrame);
        timeline.setCycleCount(1);
        timeline.play();
    }

    public static void show() {
        mainStage.show();
    }

    public static void hide() {
        mainStage.hide();
    }
}
