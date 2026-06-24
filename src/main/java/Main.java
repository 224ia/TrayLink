import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    static void main(String[] args) {
        launch(args);
    }

    @Override
    public void init() {
        FirebaseConnection.init();
    }

    @Override
    public void start(Stage stage) throws Exception {
        Logger.setDebugMode(true);

        MainWindow.createMainWindow(stage, "main_window.fxml");
        TrayWindow.createTrayWindow("tray_window.fxml");
        FirebaseConnection.addChatEvent(TrayWindow::updateMessage);

        MainWindow.show();
    }
}
