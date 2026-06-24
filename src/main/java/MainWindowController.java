import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.gson.Gson;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import javafx.stage.Window;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.*;

public class MainWindowController {
    /*
    Chat tab
    */

    @FXML private TextField inputTextField;
    @FXML private ImageView imageView;

    private byte[] currentImageBytes;
    private Image defaultImage;

    @FXML
    public void onDrawImageClick() {

    }

    @FXML
    public void onImportImageClick(ActionEvent event) throws IOException {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose image to send");

        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image files", "*.png", "*.jpg", "*.gif")
        );

        Window window = ((Node) event.getSource()).getScene().getWindow();
        File file = fileChooser.showOpenDialog(window);
        if (file != null && Files.exists(file.toPath())) {
            currentImageBytes = Files.readAllBytes(file.toPath());
            ByteArrayInputStream bais = new ByteArrayInputStream(currentImageBytes);
            Image image = new Image(bais);
            imageView.setImage(image);
        }
    }

    @FXML
    public void onConfirmButtonClick() {
        String text = inputTextField.getText();
        if (!text.isEmpty() || currentImageBytes != null) {
            String imageEncoded = "";
            if (currentImageBytes != null) {
                imageEncoded = Base64.getEncoder().encodeToString(currentImageBytes);
            }

            Map<String, String> values = Map.of("text", text, "image", imageEncoded);
            String json = new Gson().toJson(values, Map.class);

            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("chat");
            ref.setValueAsync(json);

            inputTextField.clear();
            imageView.setImage(defaultImage);
            currentImageBytes = null;
        }
    }

    /*
    Settings tab
    */

    @FXML private ChoiceBox<String> themeChoiceBox;
    @FXML private ChoiceBox<String> languageChoiceBox;
    @FXML private ChoiceBox<String> connectionMethodChoiceBox;

    // Test flat values
    public static final List<String> themes = List.of("Light", "Dark");
    public static final List<String> languages = List.of("English", "Русский", "Українська", "Polska");
    public static final List<String> connectionMethods = List.of("Firebase", "Telegram", "Supabase");

    @FXML private Circle connectionCircleIndicator;
    @FXML private Label connectionLabelIndicator;

    @FXML
    public void initialize() {
        InputStream inputStream = getClass().getResourceAsStream("default.png");
        if (inputStream != null) {
            defaultImage = new Image(inputStream);
        } else {
            defaultImage = null;
            Logger.warn("No default image in package");
        }

        if (themeChoiceBox != null) {
            themeChoiceBox.setItems(FXCollections.observableList(themes));
            themeChoiceBox.setValue(themes.getFirst());
        }
        if (languageChoiceBox != null) {
            languageChoiceBox.setItems(FXCollections.observableList(languages));
            languageChoiceBox.setValue(languages.getFirst());
        }
        if (connectionMethodChoiceBox != null) {
            connectionMethodChoiceBox.setItems(FXCollections.observableList(connectionMethods));
            connectionMethodChoiceBox.setValue(connectionMethods.getFirst());
        }
    }

    @FXML
    public void onExitButton() {
        System.exit(0);
    }

    public void updateConnectionIndicator(boolean connected) {
        Platform.runLater(() -> {
            if (connected) {
                connectionCircleIndicator.setFill(new Color(0.1216, 1.0, 0.2196, 1.0));
                connectionLabelIndicator.setText("Connected");
            } else {
                connectionCircleIndicator.setFill(new Color(1.0, 0.13, 0.13, 1.0));
                connectionLabelIndicator.setText("Disconnected");
            }
        });
    }
}