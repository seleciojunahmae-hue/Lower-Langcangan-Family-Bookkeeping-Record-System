import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class DeleteFamily extends JFrame {

    JTextField noField;

    public DeleteFamily() {
        setTitle("DELETE FAMILY");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        // LABEL CHANGED HERE ✅
        add(new JLabel("Enter No. to Delete:"));
        noField = new JTextField();
        add(noField);

        JButton deleteBtn = new JButton("DELETE");
        JButton backBtn = new JButton("BACK");

        add(deleteBtn);
        add(backBtn);

        deleteBtn.addActionListener(e -> deleteFamily());
        backBtn.addActionListener(e -> {
            dispose();
            new MainMenu();
        });

        setVisible(true);
    }

    void deleteFamily() {
        int no;

        try {
            no = Integer.parseInt(noField.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            // STEP 1: Convert No. → Real ID
            PreparedStatement ps1 = con.prepareStatement(
                    "SELECT id FROM family ORDER BY id ASC LIMIT 1 OFFSET ?"
            );
            ps1.setInt(1, no - 1);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {
                JOptionPane.showMessageDialog(this, "No record found");
                return;
            }

            int realId = rs.getInt("id");

            // STEP 2: Delete using REAL ID
            PreparedStatement ps2 = con.prepareStatement(
                    "DELETE FROM family WHERE id=?"
            );
            ps2.setInt(1, realId);
            ps2.executeUpdate();

            JOptionPane.showMessageDialog(this, "Family deleted successfully");
            dispose();
            new DeleteFamily();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Delete failed");
        }
    }
}
