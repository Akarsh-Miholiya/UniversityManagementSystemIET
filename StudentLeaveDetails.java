package university.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class StudentLeaveDetails extends JFrame implements ActionListener {

    Choice choiceRollNo;

    JTable tableStu;

    JButton search,print,cancel;

    StudentLeaveDetails(){

        getContentPane().setBackground(new Color(252,170,250));

        JLabel heading = new JLabel("Search by Roll Number");
        heading.setBounds(20,20,150,20);
        add(heading);

        choiceRollNo = new Choice();
        choiceRollNo.setBounds(20,40,150,20);
        add(choiceRollNo);
        try {
            connection c = new connection();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM Student");
            while (resultSet.next()){
                choiceRollNo.add(resultSet.getString("rollno"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        tableStu = new JTable();
        tableStu.setBounds(0,100,900,600);
        add(tableStu);

        JScrollPane scrollPane = new JScrollPane(tableStu);
        scrollPane.setBounds(0,100,900,600);
        add(scrollPane);
        try{
            connection c = new connection();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM Student");
            tableStu.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e){
            e.printStackTrace();
        }

        search = new JButton("Search");
        search.setBounds(20,70,80,20);
        search.addActionListener(this);
        add(search);

        print = new JButton("Print");
        print.setBounds(120,70,80,20);
        print.addActionListener(this);
        add(print);

        cancel = new JButton("Cancel");
        cancel.setBounds(220,70,80,20);
        cancel.addActionListener(this);
        add(cancel);

        setSize(900,700);
        setLocation(300,100);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==search){
            String q = "SELECT * FROM StudentLeave WHERE rollno = '"+choiceRollNo.getSelectedItem()+"'";
            try {
                connection c = new connection();
                ResultSet resultSet = c.statement.executeQuery(q);
                tableStu.setModel(DbUtils.resultSetToTableModel(resultSet));
            }catch (Exception E){
                E.printStackTrace();
            }
        } else if (e.getSource()==print) {
            try {
                tableStu.print();
            }catch (Exception E){
                E.printStackTrace();
            }
        }
        else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new StudentLeaveDetails();
    }
}
