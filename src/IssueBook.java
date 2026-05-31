import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Date;

public class IssueBook extends JFrame {

    JTextField book, student;

    public IssueBook() {

        setSize(300,200);
        setLayout(new GridLayout(3,2));

        add(new JLabel("Book"));
        book = new JTextField();
        add(book);

        add(new JLabel("Student"));
        student = new JTextField();
        add(student);

        JButton btn = new JButton("Issue");
        add(btn);

        btn.addActionListener(e -> issue());

        setVisible(true);
    }

    void issue() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO issue_book(book_name,student_name,issue_date) VALUES (?,?,?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, book.getText());
            pst.setString(2, student.getText());
            pst.setDate(3, new Date(System.currentTimeMillis()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Issued");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}