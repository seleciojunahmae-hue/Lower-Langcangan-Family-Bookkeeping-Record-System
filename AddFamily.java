import javax.swing.*;
import java.sql.*;
import java.awt.*;

public class AddFamily extends JFrame {

    JTextField fname, head, members, purok, contact;

    public AddFamily() {
        setTitle("ADD FAMILY");
        setSize(400, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ===== MAIN PANEL =====
        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));

        fname = new JTextField();
        head = new JTextField();
        members = new JTextField();
        purok = new JTextField();
        contact = new JTextField();

        panel.add(new JLabel("Family Name:"));
        panel.add(fname);

        panel.add(new JLabel("Head of Family:"));
        panel.add(head);

        panel.add(new JLabel("Members:"));
        panel.add(members);

        panel.add(new JLabel("Purok:"));
        panel.add(purok);

        panel.add(new JLabel("Contact:"));
        panel.add(contact);

        JButton saveBtn = new JButton("SAVE");
        JButton backBtn = new JButton("BACK");

        panel.add(saveBtn);
        panel.add(backBtn);

        add(panel);

        // ===== SAVE BUTTON =====
        saveBtn.addActionListener(e -> saveFamily());

        // ===== BACK BUTTON =====
        backBtn.addActionListener(e -> {
            dispose();          // close Add Family
            new MainMenu();     // go back to Main Menu
        });

        setVisible(true);
    }

    // ===== SAVE LOGIC =====
    void saveFamily() {
        try {
            if (fname.getText().isEmpty() || head.getText().isEmpty() || members.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields");
                return;
            }

            int memberCount;
            try {
                memberCount = Integer.parseInt(members.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Members must be a number");
                return;
            }

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO family VALUES (NULL,?,?,?,?,?)"
            );

            ps.setString(1, fname.getText());
            ps.setString(2, head.getText());
            ps.setInt(3, memberCount);
            ps.setString(4, purok.getText());
            ps.setString(5, contact.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Family added successfully");
            dispose();
            new MainMenu(); // return after save

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving data");
        }
    }
}
