package finalescape;

import finalescape.ui.GameWindow;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Cross-platform look so our colors work on Windows, Mac and Linux
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ignored) {
                // If it fails, Java just uses the default look
            }
            new GameWindow().setVisible(true);
        });
    }
}
