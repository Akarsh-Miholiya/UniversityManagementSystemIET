package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class StudentFeeForm extends JFrame implements ActionListener {

    Choice choiceRollno;

    JComboBox courseBox,DepartmentBox,semesterBox;

    JButton update,pay,back;

    JLabel totalAmount;

    StudentFeeForm(){

        getContentPane().setBackground(new Color(210,252,251));

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/fee.png"));
        Image i2 = i1.getImage().getScaledInstance(500,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(400,50,500,300);
        add(img);

        JLabel rollno = new JLabel("Select Roll Number");
        rollno.setBounds(40,60,150,20);
        rollno.setFont(new Font("Tahoma",Font.BOLD,12));
        add(rollno);

        choiceRollno = new Choice();
        choiceRollno.setBounds(200,60,150,20);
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
        name.setBounds(40,100,150,20);
        add(name);

        JLabel textName = new JLabel();
        textName.setBounds(200,100,150,20);
        add(textName);

        JLabel fName = new JLabel("Father Name");
        fName.setBounds(40,140,150,20);
        add(fName);

        JLabel textfName = new JLabel();
        textfName.setBounds(200,140,150,20);
        add(textfName);

        try{
            connection c = new connection();
            String query = "SELECT * FROM Student WHERE rollno = '"+choiceRollno.getSelectedItem()+"' ";
            ResultSet resultSet = c.statement.executeQuery(query);
            while (resultSet.next()){
                textName.setText(resultSet.getString("name"));
                textfName.setText(resultSet.getString("fname"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        choiceRollno.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                try{
                    connection c = new connection();
                    String query = "SELECT * FROM Student WHERE rollno = '"+choiceRollno.getSelectedItem()+"' ";
                    ResultSet resultSet = c.statement.executeQuery(query);
                    while (resultSet.next()){
                        textName.setText(resultSet.getString("name"));
                        textfName.setText(resultSet.getString("fname"));
                    }
                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });

        JLabel course = new JLabel("Course");
        course.setBounds(40,180,150,20);
        add(course);

        //stores courses detail and we will declare a comboBox for dropDown
        String courses[] = {"BTech","BBA","B.com","BSc","BA","MSc","M.com","MA","MBA","MCA"};

        courseBox = new JComboBox(courses);
        courseBox.setBounds(200,180,150,20);
        add(courseBox);

        JLabel branch = new JLabel("Branch");
        branch.setBounds(40,220,150,20);
        add(branch);

        String Departments[] = {"Computer Science","Information Technology","Civil Engineering","Mechanical Engineering"};

        DepartmentBox = new JComboBox(Departments);
        DepartmentBox.setBounds(200,220,150,20);
        add(DepartmentBox);

        JLabel semester = new JLabel("Semester");
        semester.setBounds(40,260,150,20);
        add(semester);

        String sems[] = {"semester1","semester2","semester3","semester4","semester5","semester6","semester7","semester8"};

        semesterBox = new JComboBox(sems);
        semesterBox.setBounds(200,260,150,20);
        add(semesterBox);

        JLabel total = new JLabel("Total Payable");
        total.setBounds(40,300,150,20);
        add(total);

        totalAmount = new JLabel();
        totalAmount.setBounds(200,300,150,20);
        add(totalAmount);

        update = new JButton("Update");
        update.setBounds(30,380,100,25);
        update.addActionListener(this);
        add(update);

        pay = new JButton("Pay");
        pay.setBounds(150,380,100,25);
        pay.addActionListener(this);
        add(pay);

        back = new JButton("Back");
        back.setBounds(270,380,100,25);
        back.addActionListener(this);
        add(back);

        setSize(900,500);
        setLocation(300,100);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==update){
            String course = (String) courseBox.getSelectedItem();
            String semester = (String) semesterBox.getSelectedItem();
           try{
               connection c = new connection();
               ResultSet resultSet = c.statement.executeQuery("SELECT * FROM Fee WHERE course = '"+course+"' ");
               while (resultSet.next()){
                    totalAmount.setText(resultSet.getString(semester));
               }
           }catch (Exception E){
               E.printStackTrace();
           }
        } else if (e.getSource()==pay) {
            String rollno = choiceRollno.getSelectedItem();
            String course = (String) courseBox.getSelectedItem();
            String branch = (String) DepartmentBox.getSelectedItem();
            String semester = (String) semesterBox.getSelectedItem();
            String total = totalAmount.getText();
            try{
                connection c = new connection();
                String Q = "INSERT INTO FeeCollege VALUES ('"+rollno+"','"+course+"','"+branch+"','"+semester+"','"+total+"')";
                c.statement.executeUpdate(Q);

                JOptionPane.showMessageDialog(null,"Fee Submitted Successfully");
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
        new StudentFeeForm();
    }
}
