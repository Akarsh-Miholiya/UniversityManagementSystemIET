package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class UpateTeaherDetails extends JFrame implements ActionListener {

    JTextField textAddress,textphone,textEmail,textAadharno,textCourse,textBranch;

    JLabel emptext;

    JButton update , cancel;

    Choice choiceEmpId;

    UpateTeaherDetails(){

        getContentPane().setBackground(new Color(166,164,252));

        JLabel heading = new JLabel("Update Teacher Details");
        heading.setBounds(50,10,500,50);
        heading.setFont(new Font("Serif",Font.BOLD,35));
        add(heading);

        JLabel selectEmployeeId = new JLabel("Select Employee ID");
        selectEmployeeId.setBounds(50,100,200,20);
        selectEmployeeId.setFont(new Font("Serif",Font.BOLD,20));
        add(selectEmployeeId);

        choiceEmpId = new Choice();
        choiceEmpId.setBounds(250,100,200,20);
         add(choiceEmpId);
         try{
             connection c = new connection();
             ResultSet resultSet = c.statement.executeQuery("SELECT * FROM Teacher");
             while (resultSet.next()){
                 choiceEmpId.add(resultSet.getString("empId"));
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

        emptext = new JLabel("Employee ID");
        emptext.setBounds(50,200,500,30);
        emptext.setFont(new Font("Serif",Font.BOLD,20));
        add(emptext);

        JLabel textempId = new JLabel();
        textempId.setBounds(180,200,500,30);
        textempId.setFont(new Font("Serif",Font.BOLD,20));
        add(textempId);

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
        textM12.setBounds(170,350,200,25);
        textM12.setFont(new Font("Serif",Font.BOLD,20));
        add(textM12);

        JLabel Aadharno = new JLabel("Aadhar no");
        Aadharno.setBounds(400,350,500,30);
        Aadharno.setFont(new Font("Serif",Font.BOLD,20));
        add(Aadharno);

        textAadharno = new JTextField();
        textAadharno.setBounds(550,350,200,25);
        add(textAadharno);

        JLabel qualification = new JLabel("Qualification");
        qualification.setBounds(50,400,500,30);
        qualification.setFont(new Font("Serif",Font.BOLD,20));
        add(qualification);

        textCourse = new JTextField();
        textCourse.setBounds(170,400,200,30);
        add(textCourse);

        JLabel department = new JLabel("Department");
        department.setBounds(400,400,500,30);
        department.setFont(new Font("Serif",Font.BOLD,20));
        add(department);

        textBranch = new JTextField();
        textBranch.setBounds(550,400,200,30);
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
            String q = "SELECT * FROM Teacher WHERE empId = '"+choiceEmpId.getSelectedItem()+"'";
            ResultSet resultSet = c.statement.executeQuery(q);
            while (resultSet.next()){
                textname.setText(resultSet.getString("name"));
                textfname.setText(resultSet.getString("fname"));
                emptext.setText(resultSet.getString("empId"));
                textdob.setText(resultSet.getString("dob"));
                textAddress.setText(resultSet.getString("address"));
                textphone.setText(resultSet.getString("phone"));
                textEmail.setText(resultSet.getString("email"));
                textM10.setText(resultSet.getString("Class_X"));
                textM12.setText(resultSet.getString("Class_XII"));
                textAadharno.setText(resultSet.getString("aadharno"));
                textCourse.setText(resultSet.getString("qualification"));
                textBranch.setText(resultSet.getString("department"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        //jese  ki hmne agar dusra item/empid selcet kia toh uski detail bhi aani chahiye uske liye ham itemlistener ka  use krege
        choiceEmpId.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                try {
                    connection c = new connection();
                    String q = "SELECT * FROM Teacher WHERE empId = '"+choiceEmpId.getSelectedItem()+"'";
                    ResultSet resultSet = c.statement.executeQuery(q);
                    while (resultSet.next()){
                        textname.setText(resultSet.getString("name"));
                        textfname.setText(resultSet.getString("fname"));
                        textempId.setText(resultSet.getString("empId"));
                        textdob.setText(resultSet.getString("dob"));
                        textAddress.setText(resultSet.getString("address"));
                        textphone.setText(resultSet.getString("phone"));
                        textEmail.setText(resultSet.getString("email"));
                        textM10.setText(resultSet.getString("Class_X"));
                        textM12.setText(resultSet.getString("Class_XII"));
                        textAadharno.setText(resultSet.getString("aadharno"));
                        textCourse.setText(resultSet.getString("qualification"));
                        textBranch.setText(resultSet.getString("department"));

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
            String empId = choiceEmpId.getSelectedItem();
            //textAddress,textphone,textEmail,textAadharno,textCourse
            String address = textAddress.getText();
            String phone = textphone.getText();
            String email = textEmail.getText();
            String aadharno = textAadharno.getText();
            String course = textCourse.getText();
            String department = textBranch.getText();
            try{
                connection c = new connection();
                String q ="UPDATE Teacher SET address='"+address+"',phone='"+phone+"',email='"+email+"',aadharno='"+aadharno+"',qualification='"+course+"',department='"+department+"' WHERE empId='"+empId+"'";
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
        new UpateTeaherDetails();
    }
}
