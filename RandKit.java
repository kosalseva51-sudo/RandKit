import javax.swing.*;

public class RandKit extends JFrame {
    public RandKit() {
        super("RandKit");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 700);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RandKit().setVisible(true));
    }
}