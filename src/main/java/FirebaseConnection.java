import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;

import java.io.IOException;
import java.io.InputStream;

public class FirebaseConnection {
    public static void init() {
        InputStream serviceAccount = Main.class.getClassLoader()
                .getResourceAsStream("serviceAccountKey.json");
        if (serviceAccount == null) {
            throw new RuntimeException("serviceAccountKey.json wasn't been found");
        }

        try {
            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .setDatabaseUrl("https://traylink-be810-default-rtdb.europe-west1.firebasedatabase.app")
                    .build();

            FirebaseApp.initializeApp(options);

            System.out.println("Firebase was successfully initialised");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
