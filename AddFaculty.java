package university.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class AddFaculty extends JFrame implements ActionListener {

    JTextField textName,textFname,textAddress,textphone,textEmail,textM10,textM12,textAadharno;
    JLabel emptext;
    JDateChooser cdob;

    JButton submit , cancel;

    //works as dropdown for courses array in qualification section
    JComboBox courses,DepartmentBox;

    Random ran = new Random();//helps to generate random numbers
    //this will help that it can only generate 4 digits random numbers
    //ab ye jo 4digit number h isko hame niche show krna pdega toh uske liye ham pehle hi ek Jlabel declare kra denge globally
    long f4 = Math.abs((ran.nextLong() % 9000L) + 1000L );

    AddFaculty(){

        getContentPane().setBackground(new Color(166,164,252));

        JLabel heading = new JLabel("New Teacher Details");
        heading.setBounds(310,30,500,50);
        heading.setFont(new Font("Serif",Font.BOLD,30));
        add(heading);

        JLabel name = new JLabel("Name");
        name.setBounds(50,150,500,30);
        name.setFont(new Font("serif",Font.BOLD,20));
        add(name);

        textName = new JTextField();
        textName.setBounds(170,155,200,25);
        add(textName);

        JLabel fname = new JLabel("Father Name");
        fname.setBounds(400,150,500,30);
        fname.setFont(new Font("serif",Font.BOLD,20));
        add(fname);

        textFname = new JTextField();
        textFname.setBounds(550,155,200,25);
        add(textFname);

        JLabel empId = new JLabel("Employee ID");
        empId.setBounds(50,200,500,30);
        empId.setFont(new Font("Serif",Font.BOLD,20));
        add(empId);

        //""- isko isliye pass kraya jese ki apne pass koi specific number h usse hi start krani ho apni empId
        //toh ham usko iss empty string m daal skte h uske baad aage k 4digits random print honge
        emptext = new JLabel("1556"+f4);
        emptext.setBounds(180,200,500,30);
        emptext.setFont(new Font("Serif",Font.BOLD,20));
        add(emptext);

        JLabel dob =new JLabel("Date Of Birth");
        dob.setBounds(400,200,500,30);
        dob.setFont(new Font("Serif",Font.BOLD,20));
        add(dob);

        cdob = new JDateChooser();
        cdob.setBounds(550,200,200,25);
        add(cdob);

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

        textM10 = new JTextField();
        textM10.setBounds(550,300,200,25);
        add(textM10);

        JLabel M12 = new JLabel("Class XII(%)");
        M12.setBounds(50,350,500,30);
        M12.setFont(new Font("Serif",Font.BOLD,20));
        add(M12);

        textM12 = new JTextField();
        textM12.setBounds(170,350,200,25);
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

        //stores courses detail and we will declare a comboBox for dropDown
        String course[] = {"B.Tech","BBA","B.com","BSc","BA","MSc","M.com","MA","MBA","MCA"};

        courses = new JComboBox(course);
        courses.setBounds(170,400,200,30);
        add(courses);

        JLabel department = new JLabel("Department");
        department.setBounds(400,400,500,30);
        department.setFont(new Font("Serif",Font.BOLD,20));
        add(department);

        String Departments[] = {"Computer Science","Information Technology","Civil Engineering","Mechanical Engineering"};

        DepartmentBox = new JComboBox(Departments);
        DepartmentBox.setBounds(550,400,200,30);
        add(DepartmentBox);

        submit = new JButton("Submit");
        submit.setBounds(300,500,100,30);
        submit.setForeground(Color.WHITE);
        submit.setBackground(Color.BLACK);
        submit.addActionListener(this);
        add(submit);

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
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()== submit){
            String name = textName.getText();
            String fname = textFname.getText();
            String empId = emptext.getText();
            String dob = ((JTextField) cdob.getDateEditor().getUiComponent()).getText();
            String address = textAddress.getText();
            String phone = textphone.getText();
            String email = textEmail.getText();
            String x = textM10.getText();
            String xii = textM12.getText();
            String aadharno = textAadharno.getText();
            String qualification = (String) courses.getSelectedItem();
            String department =(String) DepartmentBox.getSelectedItem();

            try{
                // [ '"+ +"' ]--> the variable inside this stores values in DB respectively
                String q = "INSERT INTO Teacher VALUES ('"+name+"','"+fname+"','"+empId+"','"+dob+"','"+address+"','"+phone+"','"+email+"','"+x+"','"+xii+"','"+aadharno+"','"+qualification+"','"+department+"')";
                connection c =new connection();
                c.statement.executeUpdate(q);
                //iska use krte h message ko show krne k liye
                JOptionPane.showMessageDialog(null,"Details Inserted");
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
        new AddFaculty();
    }
}
