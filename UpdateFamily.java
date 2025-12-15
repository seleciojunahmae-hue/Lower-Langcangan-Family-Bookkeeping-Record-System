import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class UpdateFamily extends JFrame {

    JTable table;
    DefaultTableModel model;
    JTextField fname, head, members, purok, contact;

    public UpdateFamily() {
        setTitle("UPDATE FAMILY");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // TABLE MODEL
        model = new DefaultTableModel(
                new String[]{"ID", "No.", "Family Name", "Head", "Members", "Purok", "Contact"}, 0
        );
        table = new JTable(model);

        loadData();

        // HIDE REAL ID COLUMN
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        table.getColumnModel().getColumn(0).setPreferredWidth(0);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // FORM
        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
        fname = new JTextField();
        head = new JTextField();
        members = new JTextField();
        purok = new JTextField();
        contact = new JTextField();

        panel.add(new JLabel("Family Name:"));
        panel.add(fname);
        panel.add(new JLabel("Head:"));
        panel.add(head);
        panel.add(new JLabel("Members:"));
        panel.add(members);
        panel.add(new JLabel("Purok:"));
        panel.add(purok);
        panel.add(new JLabel("Contact:"));
        panel.add(contact);

        JButton updateBtn = new JButton("UPDATE");
        JButton backBtn = new JButton("BACK");

        updateBtn.addActionListener(e -> updateData());
        backBtn.addActionListener(e -> {
            dispose();
            new MainMenu();
        });

        panel.add(updateBtn);
        panel.add(backBtn);

        add(panel, BorderLayout.SOUTH);

        // TABLE CLICK → LOAD TO FIELDS
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                fname.setText(model.getValueAt(row, 2).toString());
                head.setText(model.getValueAt(row, 3).toString());
                members.setText(model.getValueAt(row, 4).toString());
                purok.setText(model.getValueAt(row, 5).toString());
                contact.setText(model.getValueAt(row, 6).toString());
            }
        });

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
                        rs.getInt("id"), // REAL ID (hidden)
                        no++,            // DISPLAY No.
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

    void updateData() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a record");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE family SET family_name=?, head=?, members=?, purok=?, contact=? WHERE id=?"
            );

            ps.setString(1, fname.getText());
            ps.setString(2, head.getText());
            ps.setInt(3, Integer.parseInt(members.getText()));
            ps.setString(4, purok.getText());
            ps.setString(5, contact.getText());
            ps.setInt(6, id);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Updated successfully");

            dispose();
            new UpdateFamily();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Update failed");
        }
    }
}
