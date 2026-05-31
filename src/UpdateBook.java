import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateBook extends JFrame {

    JTextField bookName;
    JTextField author;
    JTextField quantity;

    public UpdateBook() {

        setTitle("Update Book");
        setSize(450,250);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(4,2,10,10));

        add(new JLabel("Book Name"));

        bookName = new JTextField();
        add(bookName);

        add(new JLabel("New Author"));

        author = new JTextField();
        add(author);

        add(new JLabel("New Quantity"));

        quantity = new JTextField();
        add(quantity);

        JButton btn = new JButton("Update");
        add(btn);

        btn.addActionListener(e -> updateBook());

        setVisible(true);
    }

    void updateBook() {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "UPDATE books SET author=?, quantity=? WHERE book_name=?";

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setString(1, author.getText());
            pst.setInt(2,
                    Integer.parseInt(quantity.getText()));
            pst.setString(3, bookName.getText());

            int rows = pst.executeUpdate();

            if(rows > 0)
                JOptionPane.showMessageDialog(this,
                        "Book Updated");
            else
                JOptionPane.showMessageDialog(this,
                        "Book Not Found");

        } catch(Exception e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }
}