import com.google.firebase.database.*;

import javax.swing.*;
import java.awt.*;

public class Window {
    private final JFrame window;

    public enum UserType {
        SENDER, RECIPIENT
    }

    public Window(int width, int height, UserType userType) {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Rectangle screenBounds = ge.getMaximumWindowBounds();

        int x = screenBounds.width - width - 10;
        int y = screenBounds.height - height - 10;

        this(width, height, x, y, userType);
    }

    public Window(int width, int height, int x, int y, UserType userType) {
        window = new JFrame();
        window.setUndecorated(true);
        window.setSize(width, height);
        window.setLocation(x, y);
        window.getContentPane().setBackground(Color.GRAY);

        window.setLayout(new BoxLayout(window.getContentPane(), BoxLayout.Y_AXIS));

        JTextField inputTextField = new JTextField("Input message");
        JButton confirmButton = new JButton("Confirm");
        JLabel outputTextLabel = new JLabel("Output");

        window.add(inputTextField);
        window.add(confirmButton);
        window.add(outputTextLabel);

        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("chat");
        switch (userType) {
            case SENDER -> confirmButton.addActionListener(_ -> {
                ref.setValueAsync(inputTextField.getText());
                inputTextField.setText("");
            });
            case RECIPIENT -> ref.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    String input = dataSnapshot.getValue(String.class);
                    SwingUtilities.invokeLater(() -> outputTextLabel.setText(input));
                }

                @Override
                public void onCancelled(DatabaseError databaseError) {
                    System.err.println("Database error: " + databaseError.getMessage());
                }
            });
        }

        window.setFocusable(true);
        window.setVisible(true);
    }

    public void dispose() {
        window.dispose();
    }
}
