import com.google.firebase.database.*;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class MainWindow {
    private static Stage stage;

    private static MainWindowController controller;

    public static void createMainWindow(Stage stage, String path) throws IOException {
        if (path == null) {
            Logger.error("Path can't be null");
            throw new IllegalArgumentException("Path can't be null");
        }

        MainWindow.stage = stage;

        Platform.setImplicitExit(false);
        stage.setOnCloseRequest(windowEvent -> {
            windowEvent.consume();
            hide();
        });

        // UI loading
        FXMLLoader loader = new FXMLLoader(Main.class.getResource(path));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        stage.setScene(scene);

        controller = loader.getController();

        FirebaseConnection.addConnectionEvent(controller::updateConnectionIndicator);

        createTrayIcon();
    }

    private static void createTrayIcon() {
        if (!SystemTray.isSupported()) {
            Logger.warn("System tray isn't supported");
        }

        try {
            SystemTray tray = SystemTray.getSystemTray();

            Image image = Toolkit.getDefaultToolkit().createImage(new byte[0]);
            TrayIcon trayIcon = new TrayIcon(image, "TrayLink");

            trayIcon.addActionListener(_ -> Platform.runLater(MainWindow::show));

            MenuItem openButton = new MenuItem("Open Control Panel");
            openButton.addActionListener(_ -> Platform.runLater(MainWindow::show));

            MenuItem exitButton = new MenuItem("Exit");
            exitButton.addActionListener(_ -> {
                tray.remove(trayIcon);
                System.exit(0);
            });

            PopupMenu popupMenu = new PopupMenu();
            popupMenu.add(openButton);
            popupMenu.add(exitButton);
            trayIcon.setPopupMenu(popupMenu);

            tray.add(trayIcon);
        } catch (AWTException e) {
            throw new RuntimeException(e);
        }
    }

    public static void show() {
        if (stage != null) {
            stage.show();
            stage.toFront();
        }
    }

    public static void hide() {
        if (stage != null) {
            stage.hide();
        }
    }
}
