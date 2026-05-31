import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteStudent extends JFrame {

    JTextField studentName;

    public DeleteStudent() {

        setTitle("Delete Student");
        setSize(400,200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(2,2,10,10));

        add(new JLabel("Student Name"));

        studentName = new JTextField();
        add(studentName);

        JButton btn = new JButton("Delete Student");
        add(btn);

        btn.addActionListener(e -> deleteStudent());

        setVisible(true);
    }

    void deleteStudent() {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "DELETE FROM students WHERE student_name=?";

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setString(1, studentName.getText());

            int rows = pst.executeUpdate();

            if(rows > 0)
                JOptionPane.showMessageDialog(this,
                        "Student Deleted");
            else
                JOptionPane.showMessageDialog(this,
                        "Student Not Found");

        } catch(Exception e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }
}