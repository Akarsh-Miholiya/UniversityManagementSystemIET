package university.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class StudentLeave extends JFrame implements ActionListener {

    Choice choiceRollno,chooseTime;

    JDateChooser leaveDate;

    JButton submit,cancel;

    StudentLeave(){

        getContentPane().setBackground(new Color(210,232,252));

        JLabel heading = new JLabel("Apply Leave (Student)");
        heading.setBounds(40,50,300,30);
        heading.setFont(new Font("Tahoma",Font.BOLD,20));
        add(heading);

        JLabel seRollNo = new JLabel("Search By Roll Number");
        seRollNo.setBounds(60,100,200,20);
        seRollNo.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(seRollNo);

        choiceRollno = new Choice();
        choiceRollno.setBounds(60,130,200,20);
        add(choiceRollno);

        try {
            connection c = new connection();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM Student");
            while(resultSet.next()){
                choiceRollno.add(resultSet.getString("rollno"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel date = new JLabel("Date");
        date.setBounds(60,180,200,20);
        date.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(date);

        leaveDate =new JDateChooser();
        leaveDate.setBounds(60,210,200,20);
        add(leaveDate);

        JLabel time = new JLabel("Time Duration");
        time.setBounds(60,250,200,20);
        time.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(time);

        chooseTime = new Choice();
        chooseTime.setBounds(60,280,200,20);
        chooseTime.add("Full Day");
        chooseTime.add("Half Day");
        add(chooseTime);

        submit = new JButton("Submit");
        submit.setBounds(60,350,100,30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(180,350,100,30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);

        setSize(500,500);
        setLocation(550,100);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()== submit){
            String rollno = choiceRollno.getSelectedItem();
            String date = ((JTextField) leaveDate.getDateEditor().getUiComponent()).getText();
            String time = chooseTime.getSelectedItem();
            try{
                String q = "INSERT INTO StudentLeave VALUES ('"+rollno+"','"+date+"','"+time+"')";
                connection c = new connection();
                c.statement.executeUpdate(q);
                JOptionPane.showMessageDialog(null,"Leave Confirmed");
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
        new StudentLeave();
    }

}

