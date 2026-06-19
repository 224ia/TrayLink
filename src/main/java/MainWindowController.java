import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class MainWindowController {
    @FXML private TextField inputTextField;

    @FXML
    public void onConfirmButtonClick() {
        String text = inputTextField.getText();
        if (text != null) {
            DatabaseReference ref = FirebaseDatabase.getInstance().getReference("chat");
            ref.setValueAsync(text);

            TrayWindow.show();
            inputTextField.clear();
        }
    }
}