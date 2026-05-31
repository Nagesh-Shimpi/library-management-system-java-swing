import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ReturnBook extends JFrame {

    JTextField book;

    public ReturnBook() {

        setSize(300,150);
        setLayout(new GridLayout(2,2));

        add(new JLabel("Book"));
        book = new JTextField();
        add(book);

        JButton btn = new JButton("Return");
        add(btn);

        btn.addActionListener(e -> remove());

        setVisible(true);
    }

    void remove() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM issue_book WHERE book_name=?";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, book.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Returned");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}