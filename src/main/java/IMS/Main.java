package IMS;
import javax.swing.SwingUtilities;
/**
 * Launches the Inventory Management System application.
 *
 * <p>Uses {@link javax.swing.SwingUtilities} to create the {@link GUI} on the
 * Swing event-dispatch thread. The GUI coordinates user interactions and
 * database access.</p>
 *
 * <p>Course: CEN 3024 - Software Development 1<br>
 * Class: Main</p>
 *
 * @author Kelly Wilburn
 * @since November 16, 2026
 * @see GUI
 */
public class Main {

    /**
     * Constructs a Main instance. The application starts through the static {@link #main(String[])} method.
     */
    public Main() {
    }

    /**
     * Starts the application {@link GUI} on the Swing event-dispatch thread.
     * @param args command-line arguments; not used
     */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new GUI());

    }

}
