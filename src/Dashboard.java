import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Dashboard extends JFrame {
    JButton addBook, viewBooks, addStudent, viewStudents;
    JButton searchBook, issueBook, returnBook;
    JButton deleteBook, deleteStudent, updateBook, viewIssued;

    JLabel bookCount, studentCount, issueCount, availableCount;

    public Dashboard() {

        setTitle("Library Management System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        // LEFT PANEL
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBounds(0,0,300,900);
        leftPanel.setBackground(new Color(20,20,40));
        add(leftPanel);

        JLabel title = new JLabel("LIBRARY SYSTEM");
        title.setBounds(40,30,250,40);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        leftPanel.add(title);

        // Buttons
        addBook = createBtn("Add Book",30,100);
        viewBooks = createBtn("View Books",30,160);
        searchBook = createBtn("Search Book",30,220);
        addStudent = createBtn("Add Student",30,280);
        viewStudents = createBtn("View Students",30,340);
        issueBook = createBtn("Issue Book",30,400);
        returnBook = createBtn("Return Book",30,460);

        deleteBook = createBtn("Delete Book",30,520);
        deleteStudent = createBtn("Delete Student",30,580);
        updateBook = createBtn("Update Book",30,640);
        viewIssued = createBtn("Issued Books",30,700);

        leftPanel.add(addBook);
        leftPanel.add(viewBooks);
        leftPanel.add(searchBook);
        leftPanel.add(addStudent);
        leftPanel.add(viewStudents);
        leftPanel.add(issueBook);
        leftPanel.add(returnBook);
        leftPanel.add(deleteBook);
        leftPanel.add(deleteStudent);
        leftPanel.add(updateBook);
        leftPanel.add(viewIssued);

        // RIGHT PANEL
        JPanel right = new JPanel();
        right.setLayout(null);
        right.setBounds(300,0,1300,900);
        right.setBackground(new Color(245,247,255));
        add(right);

        JLabel heading = new JLabel("Library Dashboard");
        heading.setBounds(60,30,500,50);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 40));
        right.add(heading);

        // STATS CARDS
        bookCount = createCard(right,"Total Books",60,120);
        studentCount = createCard(right,"Students",320,120);
        issueCount = createCard(right,"Issued Books",580,120);
        availableCount = createCard(right,"Available Books",840,120);

        // TEAM SECTION
        JLabel team = new JLabel("Developed By:");
        team.setBounds(60,700,300,30);
        team.setFont(new Font("Segoe UI", Font.BOLD, 18));
        right.add(team);

        JLabel t1 = new JLabel("Nagesh Shimpi (3PD24CS122)");
        t1.setBounds(60,740,400,25);
        right.add(t1);

        JLabel t2 = new JLabel("Nagaraj Bhadrashetty (3PD24CS121)");
        t2.setBounds(60,770,400,25);
        right.add(t2);

        JLabel guide = new JLabel("Guided By: Priyanka Nandyal & Surekha Mam");
        guide.setBounds(60,800,500,25);
        right.add(guide);

        // ACTIONS
        addBook.addActionListener(e -> new AddBook());
        viewBooks.addActionListener(e -> new ViewBooks());
        searchBook.addActionListener(e -> new SearchBook());
        addStudent.addActionListener(e -> new AddStudent());
        viewStudents.addActionListener(e -> new ViewStudents());
        issueBook.addActionListener(e -> new IssueBook());
        returnBook.addActionListener(e -> new ReturnBook());

        deleteBook.addActionListener(e -> new DeleteBook());
        deleteStudent.addActionListener(e -> new DeleteStudent());
        updateBook.addActionListener(e -> new UpdateBook());
        viewIssued.addActionListener(e -> new ViewIssuedBooks());

        loadStats();

        setVisible(true);
    }

    JButton createBtn(String text,int x,int y){
        JButton b=new JButton(text);
        b.setBounds(x,y,220,40);
        b.setBackground(new Color(52,152,219));
        b.setForeground(Color.WHITE);
        return b;
    }

    JLabel createCard(JPanel p,String text,int x,int y){
        JPanel card=new JPanel();
        card.setLayout(null);
        card.setBounds(x,y,220,120);
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel l1=new JLabel(text);
        l1.setBounds(20,10,200,30);

        JLabel val=new JLabel("0");
        val.setBounds(20,50,100,40);
        val.setFont(new Font("Segoe UI",Font.BOLD,28));

        card.add(l1);
        card.add(val);
        p.add(card);

        return val;
    }

    void loadStats(){
        try{
            Connection con=DBConnection.getConnection();
            Statement st=con.createStatement();

            ResultSet rs;

            rs=st.executeQuery("SELECT COUNT(*) FROM books");
            if(rs.next()) bookCount.setText(rs.getString(1));

            rs=st.executeQuery("SELECT COUNT(*) FROM students");
            if(rs.next()) studentCount.setText(rs.getString(1));

            rs=st.executeQuery("SELECT COUNT(*) FROM issue_book");
            if(rs.next()) issueCount.setText(rs.getString(1));

            rs=st.executeQuery("SELECT SUM(quantity) FROM books");
            if(rs.next()) availableCount.setText(rs.getString(1));

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args){
        new Dashboard();
    }


}
