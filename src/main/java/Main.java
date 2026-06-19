import com.google.firebase.database.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    static void main(String[] args) {
        launch(args);
    }

    @Override
    public void init() throws Exception {
        FirebaseConnection.init();
    }

    @Override
    public void start(Stage stage) throws Exception {
        TrayWindow.createTrayWindow(600, 400, "tray_window.fxml");

        Parent root = FXMLLoader.load(getClass().getResource("main_window.fxml"));
        Scene scene = new Scene(root);
        stage.setScene(scene);

        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("chat");
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String text = dataSnapshot.getValue(String.class);
                TrayWindow.updateText(text);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                System.err.println("Fail");
            }
        });

        stage.show();
    }
}
