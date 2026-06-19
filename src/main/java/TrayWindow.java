import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.awt.*;
import java.io.IOException;

public class TrayWindow {
    private static Stage mainStage;

    private static TrayWindowController controller;

    public static void createTrayWindow(int width, int height, String path) throws IOException {
        if (path == null) throw new IllegalArgumentException("Path can't be null");

        // Window that is hidden from taskbar
        Stage dummyStage = new Stage();
        dummyStage.initStyle(StageStyle.UTILITY);
        dummyStage.setOpacity(0);
        dummyStage.show();

        // Main window
        mainStage = new Stage();
        mainStage.initOwner(dummyStage);
        mainStage.initStyle(StageStyle.UNDECORATED);

        // UI loading
        FXMLLoader loader = new FXMLLoader(Main.class.getResource(path));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        mainStage.setScene(scene);

        controller = loader.getController();

        // Position above system tray
        Rectangle screenBounds = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        mainStage.setX(screenBounds.width - width - 10);
        mainStage.setY(screenBounds.height - height - 10);
    }

    public static void updateText(String text) {
        if (text != null) {
            Platform.runLater(() -> controller.changeText(text));
        }
    }

    public static void show() {
        mainStage.show();
    }

    public static void hide() {
        mainStage.hide();
    }
}
