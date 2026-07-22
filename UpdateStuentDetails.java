package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class UpdateStuentDetails extends JFrame implements ActionListener {

    JTextField textAddress,textphone,textEmail,textAadharno,textCourse,textBranch;

    JLabel rolltext;

    JButton update , cancel;

    Choice choiceRollno;

    UpdateStuentDetails(){
        getContentPane().setBackground(new Color(63, 165, 248));

        JLabel heading = new JLabel("Update Student Details");
        heading.setBounds(50,10,500,50);
        heading.setFont(new Font("Serif",Font.BOLD,35));
        add(heading);

        JLabel selectRollno = new JLabel("Select Roll Number");
        selectRollno.setBounds(50,100,200,20);
        selectRollno.setFont(new Font("Serif",Font.BOLD,20));
        add(selectRollno);

        choiceRollno = new Choice();
        choiceRollno.setBounds(250,100,200,20);
        add(choiceRollno);
        try{
            connection c = new connection();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM Student");
            while (resultSet.next()){
                choiceRollno.add(resultSet.getString("rollno"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel name = new JLabel("Name");
        name.setBounds(50,150,500,30);
        name.setFont(new Font("serif",Font.BOLD,20));
        add(name);

        JLabel textname = new JLabel();
        textname.setBounds(170,155,200,25);
        textname.setFont(new Font("serif",Font.BOLD,20));
        add(textname);

        JLabel fname = new JLabel("Father Name");
        fname.setBounds(400,150,500,30);
        fname.setFont(new Font("serif",Font.BOLD,20));
        add(fname);

        JLabel textfname = new JLabel();
        textfname.setBounds(550,155,200,25);
        textfname.setFont(new Font("serif",Font.BOLD,20));
        add(textfname);

        rolltext = new JLabel("Roll Number");
        rolltext.setBounds(50,200,500,30);
        rolltext.setFont(new Font("Serif",Font.BOLD,20));
        add(rolltext);

        JLabel textrollno = new JLabel();
        textrollno.setBounds(180,200,500,30);
        textrollno.setFont(new Font("Serif",Font.BOLD,20));
        add(textrollno);

        JLabel dob =new JLabel("Date Of Birth");
        dob.setBounds(400,200,500,30);
        dob.setFont(new Font("Serif",Font.BOLD,20));
        add(dob);

        JLabel textdob =new JLabel();
        textdob.setBounds(550,200,200,25);
        textdob.setFont(new Font("Serif",Font.BOLD,20));
        add(textdob);

        JLabel address = new JLabel("Address");
        address.setBounds(50,250,500,30);
        address.setFont(new Font("Serif",Font.BOLD,20));
        add(address);

        textAddress = new JTextField();
        textAddress.setBounds(170,255,200,25);
        add(textAddress);

        JLabel phone = new JLabel("Phone");
        phone.setBounds(400,250,500,30);
        phone.setFont(new Font("Serif",Font.BOLD,20));
        add(phone);

        textphone = new JTextField();
        textphone.setBounds(550,250,200,25);
        add(textphone);

        JLabel email = new JLabel("Email");
        email.setBounds(50,300,500,30);
        email.setFont(new Font("Serif",Font.BOLD,20));
        add(email);

        textEmail = new JTextField();
        textEmail.setBounds(170,300,200,25);
        add(textEmail);

        JLabel M10 = new JLabel("Class X (%)");
        M10.setBounds(400,300,500,30);
        M10.setFont(new Font("Serif",Font.BOLD,20));
        add(M10);

        JLabel textM10 = new JLabel();
        textM10.setBounds(550,300,200,25);
        textM10.setFont(new Font("Serif",Font.BOLD,20));
        add(textM10);

        JLabel M12 = new JLabel("Class XII(%)");
        M12.setBounds(50,350,500,30);
        M12.setFont(new Font("Serif",Font.BOLD,20));
        add(M12);

        JLabel textM12 = new JLabel();
        textM12.setBounds(180,353,200,25);
        textM12.setFont(new Font("Serif",Font.BOLD,20));
        add(textM12);

        JLabel Aadharno = new JLabel("Aadhar no");
        Aadharno.setBounds(400,350,500,30);
        Aadharno.setFont(new Font("Serif",Font.BOLD,20));
        add(Aadharno);

        textAadharno = new JTextField();
        textAadharno.setBounds(550,350,200,25);
        add(textAadharno);

        JLabel course = new JLabel("Course");
        course.setBounds(50,400,500,30);
        course.setFont(new Font("Serif",Font.BOLD,20));
        add(course);

        textCourse = new JTextField();
        textCourse.setBounds(170,400,200,25);
        add(textCourse);

        JLabel branch = new JLabel("Branch");
        branch.setBounds(400,400,500,30);
        branch.setFont(new Font("Serif",Font.BOLD,20));
        add(branch);

        textBranch = new JTextField();
        textBranch.setBounds(550,400,200,25);
        add(textBranch);

        update = new JButton("Update");
        update.setBounds(300,500,100,30);
        update.setForeground(Color.WHITE);
        update.setBackground(Color.BLACK);
        update.addActionListener(this);
        add(update);

        cancel = new JButton("Cancel");
        cancel.setBounds(450,500,100,30);
        cancel.setForeground(Color.WHITE);
        cancel.setBackground(Color.BLACK);
        cancel.addActionListener(this);
        add(cancel);

        setSize(900,700);
        setLocation(350,50);
        setLayout(null);
        setVisible(true);

        try {
            connection c = new connection();
            String q = "SELECT * FROM Student WHERE rollno = '"+choiceRollno.getSelectedItem()+"'";
            ResultSet resultSet = c.statement.executeQuery(q);
            while (resultSet.next()){
                textname.setText(resultSet.getString("name"));
                textfname.setText(resultSet.getString("fname"));
                textrollno.setText(resultSet.getString("rollno"));
                textdob.setText(resultSet.getString("dob"));
                textAddress.setText(resultSet.getString("address"));
                textphone.setText(resultSet.getString("phone"));
                textEmail.setText(resultSet.getString("email"));
                textM10.setText(resultSet.getString("Class_X"));
                textM12.setText(resultSet.getString("Class_XII"));
                textAadharno.setText(resultSet.getString("aadharno"));
                textCourse.setText(resultSet.getString("course"));
                textBranch.setText(resultSet.getString("branch"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        //jese  ki hmne agar dusra item/rollno selcet kia toh uski detail bhi aani chahiye uske liye ham itemlistener ka  use krege
        choiceRollno.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                try {
                    connection c = new connection();
                    String q = "SELECT * FROM Student WHERE rollno = '"+choiceRollno.getSelectedItem()+"'";
                    ResultSet resultSet = c.statement.executeQuery(q);
                    while (resultSet.next()){
                        textname.setText(resultSet.getString("name"));
                        textfname.setText(resultSet.getString("fname"));
                        textrollno.setText(resultSet.getString("rollno"));
                        textdob.setText(resultSet.getString("dob"));
                        textAddress.setText(resultSet.getString("address"));
                        textphone.setText(resultSet.getString("phone"));
                        textEmail.setText(resultSet.getString("email"));
                        textM10.setText(resultSet.getString("Class_X"));
                        textM12.setText(resultSet.getString("Class_XII"));
                        textAadharno.setText(resultSet.getString("aadharno"));
                        textCourse.setText(resultSet.getString("course"));
                        textBranch.setText(resultSet.getString("branch"));

                    }
                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==update){
            String rollno = choiceRollno.getSelectedItem();
            //textAddress,textphone,textEmail,textAadharno,textCourse
            String address = textAddress.getText();
            String phone = textphone.getText();
            String email = textEmail.getText();
            String aadharno = textAadharno.getText();
            String course = textCourse.getText();
            String branch = textBranch.getText();
            try{
                connection c = new connection();
                String q ="UPDATE Student SET address='"+address+"',phone='"+phone+"',email='"+email+"',aadharno='"+aadharno+"',course='"+course+"',branch='"+branch+"' WHERE rollno='"+rollno+"'";
                c.statement.executeUpdate(q);

                JOptionPane.showMessageDialog(null,"Details Updated");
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
        new UpdateStuentDetails();
    }
}
