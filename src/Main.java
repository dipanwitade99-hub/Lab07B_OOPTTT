import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TTTFrame frame = new TTTFrame();
            frame.setVisible(true);
        });
    }
}