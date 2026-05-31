import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SearchBook extends JFrame {
    JTextField searchField;
    JButton searchBtn;

    JTable table;
    DefaultTableModel model;

    public SearchBook() {

        setTitle("Search Books");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245,245,255));

        // TOP PANEL

        JPanel topPanel = new JPanel();

        JLabel title = new JLabel("🔍 Search Books");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        searchField = new JTextField(25);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 18));

        searchBtn = new JButton("Search");
        searchBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));

        topPanel.add(title);
        topPanel.add(searchField);
        topPanel.add(searchBtn);

        panel.add(topPanel, BorderLayout.NORTH);

        // TABLE

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Book Name");
        model.addColumn("Author");
        model.addColumn("Quantity");

        table = new JTable(model);

        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JScrollPane scrollPane = new JScrollPane(table);

        panel.add(scrollPane, BorderLayout.CENTER);

        add(panel);

        // LOAD ALL BOOKS FIRST

        loadAllBooks();

        searchBtn.addActionListener(e -> searchBook());

        searchField.addActionListener(e -> searchBook());

        setVisible(true);
    }

    void loadAllBooks() {

        try {

            model.setRowCount(0);

            Connection con = DBConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement("SELECT * FROM books");

            ResultSet rs = pst.executeQuery();

            while(rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("id"),
                        rs.getString("book_name"),
                        rs.getString("author"),
                        rs.getInt("quantity")
                });
            }

        } catch(Exception e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }

    void searchBook() {

        try {

            model.setRowCount(0);

            Connection con = DBConnection.getConnection();

            String text = searchField.getText().trim();

            if(text.isEmpty()) {

                loadAllBooks();
                return;
            }

            String sql =
                    "SELECT * FROM books WHERE book_name LIKE ? OR author LIKE ?";

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setString(1, "%" + text + "%");
            pst.setString(2, "%" + text + "%");

            ResultSet rs = pst.executeQuery();

            boolean found = false;

            while(rs.next()) {

                found = true;

                model.addRow(new Object[]{

                        rs.getInt("id"),
                        rs.getString("book_name"),
                        rs.getString("author"),
                        rs.getInt("quantity")
                });
            }

            if(!found) {

                JOptionPane.showMessageDialog(
                        this,
                        "No Book Found"
                );
            }

        } catch(Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Search Error : " + e.getMessage()
            );
        }
    }

}
