import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class TrayWindowController {
    @FXML private Label outputTextLabel;

    public void changeText(String text) {
        if (text != null) {
            outputTextLabel.setText(text);
        }
    }
}