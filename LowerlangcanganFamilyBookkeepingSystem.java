import javax.swing.SwingUtilities;

public class LowerlangcanganFamilyBookkeepingSystem {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Login();   // starts the system
        });
    }
}
