import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class TrayWindowController {
    @FXML private Label outputTextLabel;
    @FXML private ImageView imageView;
    @FXML private Separator separator;

    public void changeText(String text) {
        outputTextLabel.setText(text != null ? text : "");

        boolean isNotNull = text != null;
        outputTextLabel.setVisible(isNotNull);
        outputTextLabel.setManaged(isNotNull);
    }

    public void changeImage(Image image) {
        imageView.setImage(image);

        boolean isNotNull = image != null;

        imageView.setVisible(isNotNull);
        imageView.setManaged(isNotNull);

        separator.setVisible(isNotNull);
        separator.setManaged(isNotNull);
    }
}