import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddBook extends JFrame {

    JTextField name, author, qty;

    public AddBook() {

        setTitle("Add Book");
        setSize(300,200);
        setLayout(new GridLayout(4,2));

        add(new JLabel("Book Name"));
        name = new JTextField();
        add(name);

        add(new JLabel("Author"));
        author = new JTextField();
        add(author);

        add(new JLabel("Quantity"));
        qty = new JTextField();
        add(qty);

        JButton btn = new JButton("Save");
        add(btn);

        btn.addActionListener(e -> save());

        setVisible(true);
    }

    void save() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO books(book_name,author,quantity) VALUES (?,?,?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, name.getText());
            pst.setString(2, author.getText());
            pst.setInt(3, Integer.parseInt(qty.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Added");

        }catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}