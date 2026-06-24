import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.database.*;

import java.io.IOException;
import java.io.InputStream;
import java.util.function.Consumer;

public class FirebaseConnection {
    public static void init() {
        InputStream serviceAccount = Main.class.getClassLoader()
                .getResourceAsStream("serviceAccountKey.json");
        if (serviceAccount == null) {
            Logger.error("serviceAccountKey.json wasn't been found");
            throw new RuntimeException("serviceAccountKey.json wasn't been found");
        }

        try {
            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .setDatabaseUrl("https://traylink-be810-default-rtdb.europe-west1.firebasedatabase.app")
                    .build();

            FirebaseApp.initializeApp(options);

            Logger.info("Firebase was successfully initialised");
        } catch (IOException e) {
            Logger.error("Error while Firebase initialising", e);
            throw new RuntimeException(e);
        }
    }

    public static void addChatEvent(Consumer<String> event) {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("chat");
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                String json = dataSnapshot.getValue(String.class);
                if (json != null) {
                    event.accept(json);
                    ref.setValueAsync(null);
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Logger.error("Error while listening value", databaseError.toException());
            }
        });
    }

    public static void addConnectionEvent(Consumer<Boolean> event) {
        DatabaseReference connectRef = FirebaseDatabase.getInstance().getReference(".info/connected");
        connectRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                boolean connected = dataSnapshot.getValue(Boolean.class) != null && dataSnapshot.getValue(Boolean.class);
                event.accept(connected);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Logger.error("Error while listening value", databaseError.toException());
            }
        });
    }
}
