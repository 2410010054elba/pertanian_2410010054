package pertanian_2410010054;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Pertanian_2410010054 {
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel("javax.swing.plaf.NimbusLookAndFeel"); } catch (Exception ignored) { }
        SwingUtilities.invokeLater(() -> new PertanianFrame().setVisible(true));
    }
}
