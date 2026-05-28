package preuba1parcial2q2;

import javax.swing.SwingUtilities;

/**
 * Clase principal del programa.
 */
public class Preuba1Parcial2Q2 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FileAnalyzer().setVisible(true));
    }
}