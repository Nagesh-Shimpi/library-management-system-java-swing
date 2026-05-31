import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewIssuedBooks extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewIssuedBooks() {

        setTitle("Issued Books");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Book Name");
        model.addColumn("Student Name");
        model.addColumn("Issue Date");

        table = new JTable(model);

        JScrollPane scroll =
                new JScrollPane(table);

        add(scroll);

        loadData();

        setVisible(true);
    }

    void loadData() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM issue_book");

            while(rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("id"),
                        rs.getString("book_name"),
                        rs.getString("student_name"),
                        rs.getDate("issue_date")
                });
            }

        } catch(Exception e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }
}