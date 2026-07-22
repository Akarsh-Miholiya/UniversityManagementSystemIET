package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class EnterMarks extends JFrame implements ActionListener {

    Choice choiceRollno;

    JComboBox comboBoxSem;

    JTextField sub1,sub2,sub3,sub4,sub5,mrk1,mrk2,mrk3,mrk4,mrk5;

    JButton submit,cancel;

    EnterMarks(){

        getContentPane().setBackground(new Color(252,240,200));

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/exam.png"));
        Image i2 = i1.getImage().getScaledInstance(400,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(500,40,400,300);
        add(img);

        JLabel heading = new JLabel("Enter Marks of Student");
        heading.setBounds(50,0,500,50);
        heading.setFont(new Font("Tahoma",Font.BOLD,20));
        add(heading);

        JLabel seRollno = new JLabel("Search by Roll Number");
        seRollno.setBounds(50,70,150,20);
        add(seRollno);

        choiceRollno = new Choice();
        choiceRollno.setBounds(250,70,150,20);
        add(choiceRollno);
        try {
            connection c = new connection();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM Student");
            while (resultSet.next()){
                choiceRollno.add(resultSet.getString("rollno"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel sem = new JLabel("Select Semester");
        sem.setBounds(50,100,150,20);
        add(sem);

        String semester[] = {"1st Semester","2nd Semester","3rd Semester","4th Semester","5th Semester","6th Semester","7th Semester","8th Semester"};

        comboBoxSem = new JComboBox(semester);
        comboBoxSem.setBounds(250,100,150,20);
        add(comboBoxSem);

        JLabel sub = new JLabel("Enter Subject");
        sub.setBounds(100,150,150,20);
        add(sub);

        JLabel mrk = new JLabel("Enter Marks");
        mrk.setBounds(300,150,150,20);
        add(mrk);

        sub1 = new JTextField();
        sub1.setBounds(100,175,150,20);
        add(sub1);

        sub2 = new JTextField();
        sub2.setBounds(100,200,150,20);
        add(sub2);

        sub3 = new JTextField();
        sub3.setBounds(100,225,150,20);
        add(sub3);

        sub4 = new JTextField();
        sub4.setBounds(100,250,150,20);
        add(sub4);

        sub5 = new JTextField();
        sub5.setBounds(100,275,150,20);
        add(sub5);

        mrk1 = new JTextField();
        mrk1.setBounds(300,175,150,20);
        add(mrk1);

        mrk2 = new JTextField();
        mrk2.setBounds(300,200,150,20);
        add(mrk2);

        mrk3 = new JTextField();
        mrk3.setBounds(300,225,150,20);
        add(mrk3);

        mrk4 = new JTextField();
        mrk4.setBounds(300,250,150,20);
        add(mrk4);

        mrk5 = new JTextField();
        mrk5.setBounds(300,275,150,20);
        add(mrk5);

        submit = new JButton("Submit");
        submit.setBounds(150,325,100,20);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(300,325,100,20);
        cancel.addActionListener(this);
        add(cancel);

        setSize(1000,500);
        setLayout(null);
        setLocation(300,150);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==submit){
            try {
                connection c = new connection();
                String q1 = "INSERT INTO Subject VALUES ('"+choiceRollno.getSelectedItem()+"','"+comboBoxSem.getSelectedItem()+"','"+sub1.getText()+"','"+sub2.getText()+"','"+sub3.getText()+"','"+sub4.getText()+"','"+sub5.getText()+"' )";
                String q2 = "INSERT INTO Marks VALUES ('"+choiceRollno.getSelectedItem()+"','"+comboBoxSem.getSelectedItem()+"','"+mrk1.getText()+"','"+mrk2.getText()+"','"+mrk3.getText()+"','"+mrk4.getText()+"','"+mrk5.getText()+"' )";

                c.statement.executeUpdate(q1);
                c.statement.executeUpdate(q2);
                JOptionPane.showMessageDialog(null,"Marks Entered Successfully");
                setVisible(false);
            }catch (Exception E){
                E.printStackTrace();
            }
        }
        else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
     new EnterMarks();
    }
}
