import javax.swing.*;
import java.awt.*;

public class Window {
    private final JFrame window;

    public Window(int width, int height) {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Rectangle screenBounds = ge.getMaximumWindowBounds();

        int x = screenBounds.width - width - 10;
        int y = screenBounds.height - height - 10;

        this(width, height, x, y);
    }

    public Window(int width, int height, int x, int y) {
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

        confirmButton.addActionListener(e -> {
            outputTextLabel.setText(inputTextField.getText());
            inputTextField.setText("");
        });

        window.setFocusable(true);
        window.setVisible(true);
    }

    public void dispose() {
        window.dispose();
    }
}
