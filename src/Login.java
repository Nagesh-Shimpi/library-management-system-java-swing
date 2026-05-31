import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Login extends JFrame {

    JTextField user;
    JPasswordField pass;

    public Login() {

        setTitle("Admin Login");
        setSize(350,250);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Username");
        l1.setBounds(40,30,100,30);
        add(l1);

        user = new JTextField();
        user.setBounds(140,30,150,30);
        add(user);

        JLabel l2 = new JLabel("Password");
        l2.setBounds(40,80,100,30);
        add(l2);

        pass = new JPasswordField();
        pass.setBounds(140,80,150,30);
        add(pass);

        JButton login = new JButton("Login");
        login.setBounds(120,140,100,35);
        add(login);

        login.addActionListener(e -> checkLogin());

        setVisible(true);
    }

    void checkLogin() {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(
                            "SELECT * FROM admin WHERE username=? AND password=?");

            pst.setString(1, user.getText());
            pst.setString(2, String.valueOf(pass.getPassword()));

            ResultSet rs = pst.executeQuery();

            if(rs.next()) {
                JOptionPane.showMessageDialog(this,"Login Successful");
                new Dashboard();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Invalid Login");
            }

        } catch(Exception e) {
            JOptionPane.showMessageDialog(this,e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}