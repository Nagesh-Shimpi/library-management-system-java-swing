import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteBook extends JFrame {

    JTextField bookName;

    public DeleteBook() {

        setTitle("Delete Book");
        setSize(400,200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(2,2,10,10));

        add(new JLabel("Book Name"));

        bookName = new JTextField();
        add(bookName);

        JButton deleteBtn = new JButton("Delete Book");
        add(deleteBtn);

        deleteBtn.addActionListener(e -> deleteBook());

        setVisible(true);
    }

    void deleteBook() {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "DELETE FROM books WHERE book_name=?";

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setString(1, bookName.getText());

            int rows = pst.executeUpdate();

            if(rows > 0)
                JOptionPane.showMessageDialog(this,
                        "Book Deleted Successfully");
            else
                JOptionPane.showMessageDialog(this,
                        "Book Not Found");

        } catch(Exception e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }
}