import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("MAIN MENU");
        setSize(400,400);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5,1,10,10));

        JButton add = new JButton("ADD FAMILY");
        JButton update = new JButton("UPDATE FAMILY");
        JButton delete = new JButton("DELETE FAMILY");
        JButton view = new JButton("VIEW RECORDS");
        JButton logout = new JButton("LOG OUT");

        add(add); add(update); add(delete); add(view); add(logout);

        add.addActionListener(e -> new AddFamily());
        update.addActionListener(e -> new UpdateFamily());
        delete.addActionListener(e -> new DeleteFamily());
        view.addActionListener(e -> new ViewFamily());
        logout.addActionListener(e -> {
            dispose();
            new Login();
        });

        setVisible(true);
    }
}
