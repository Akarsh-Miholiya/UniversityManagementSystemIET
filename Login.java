package university.management.system;

import com.mysql.cj.protocol.Resultset;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    //kisi bhi text ko add krne ke liye isko add krna pdta h globally in our class and same for pass
   JTextField textField;

   JPasswordField passwordField;

   JButton Login,Back;
    Login(){

        JLabel labelName = new JLabel("Username");
        labelName.setBounds(40,20,100,20);
        add(labelName);//label ko frame pe add krane ke liye

        textField = new JTextField();
        textField.setBounds(110,20,150,20);
        add(textField);

        JLabel pass = new JLabel("Password");
        pass.setBounds(40,60,100,20);
        add(pass);

        passwordField = new JPasswordField();
        passwordField.setBounds(110,60,150,20);
        add(passwordField);


        Login = new JButton("Login");
        Login.setBounds(40,100,70,20);
        Login.setBackground(Color.black);
        Login.setForeground(Color.white);
        Login.addActionListener(this);//ye pta krega ki yhi button click hua h
        add(Login);

        Back = new JButton("back");
        Back.setBounds(120,100,70,20);
        Back.setBackground(Color.black);
        Back.setForeground(Color.white);
        Back.addActionListener(this);
        add(Back);

        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/second.png"));
        Image i2 = i1.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(350,20,200,200);
        add(img);

        ImageIcon bi1 = new ImageIcon(ClassLoader.getSystemResource("icon/loginback.png"));
        Image bi2 = bi1.getImage().getScaledInstance(600,300,Image.SCALE_DEFAULT);
        ImageIcon bi3 = new ImageIcon(bi2);
        JLabel image = new JLabel(bi3);
        image.setBounds(0,0,600,300);
        add(image);

        setSize(600,300);
        setLocation(500,250);
        setLayout(null);
        setVisible(true);
    }

    //Action listener ko implement karana pdta h jisse hame pta chal jaye ki jese hamne login par click
    //kia h ya back pr toh ky krna h or after (implements ActionListener) hame override karana pdta h ek
    //function ko (actionPerfomed) name se jisse ki hame pta chlega ki login ya back button ko click krne
    //ke baad ky action perform hoga or isko overide krwayege between login constructor and main class
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Login){
            String username = textField.getText();//jo name textfield m aayega vo yha store ho jayega
            String password = passwordField.getText();//same pass store ho jayega jo enter krege
       //ye jo('"+username+"') h isme jo text enter hoga vo dala h query m
            String query = " SELECT * FROM Login WHERE username='"+username+"' AND password='"+password+"' ";
            //vapas yaha pe try and catch lege kyuki yaha pe exception aane ke chances h
            try{
                //jo connection class bnayi h uska obj bnana pdega
                connection c = new connection();
                //jo data nikal ke aayega vo resultset m store hoga
                //agar hamara id pass match hogye toh jo hamare db m id-pass h vo resultset m store ho jayega
                ResultSet resultSet =c.statement.executeQuery(query);
                //ab hame check krna h ki resultSet ke andar data aaya h ki nhi aaya to we will use if-else
                if (resultSet.next()){
                    setVisible(false);
                    new main_class();
                }
                //agar resultSet m matching username or password nhi aaya to with the help of below option we will print a msg
                else {
                    //null isliye enter krte h taki jo msg h vo center m show ho
                    JOptionPane.showMessageDialog(null,"Invalid username or password");
                }

            }catch (Exception E){
                E.printStackTrace();
            }
        }
        else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
