import javax.swing.SwingUtilities;
import presentacion.EstudianteView;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EstudianteView view = new EstudianteView();
            view.setVisible(true);
        });
    }
}