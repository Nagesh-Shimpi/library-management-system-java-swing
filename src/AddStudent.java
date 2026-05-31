import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddStudent extends JFrame {

    JTextField name, course;

    public AddStudent() {

        setSize(300,200);
        setLayout(new GridLayout(3,2));

        add(new JLabel("Name"));
        name = new JTextField();
        add(name);

        add(new JLabel("Course"));
        course = new JTextField();
        add(course);

        JButton btn = new JButton("Save");
        add(btn);

        btn.addActionListener(e -> save());

        setVisible(true);
    }

    void save() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO students(student_name,course) VALUES (?,?)";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, name.getText());
            pst.setString(2, course.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Student Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}