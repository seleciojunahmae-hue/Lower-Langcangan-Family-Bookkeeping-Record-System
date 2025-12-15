import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewFamily extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewFamily() {
        setTitle("VIEW FAMILY RECORDS");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        model = new DefaultTableModel(
                new String[]{"No.", "Family", "Head", "Members", "Purok", "Contact"}, 0
        );
        table = new JTable(model);

        loadData();

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton back = new JButton("BACK");
        back.addActionListener(e -> {
            dispose();
            new MainMenu();
        });

        JPanel bottom = new JPanel();
        bottom.add(back);
        add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }

    void loadData() {
        model.setRowCount(0);
        int no = 1;

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT * FROM family ORDER BY id ASC"
            );

            while (rs.next()) {
                model.addRow(new Object[]{
                        no++,
                        rs.getString("family_name"),
                        rs.getString("head"),
                        rs.getInt("members"),
                        rs.getString("purok"),
                        rs.getString("contact")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
