package university.management.system;

import com.mysql.cj.jdbc.ConnectionImpl;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.sql.Connection;
import java.sql.ResultSet;

public class StudentDetails extends JFrame implements ActionListener {

    Choice choice;

    JTable table;

    JButton search,print,add,update,cancel;

    StudentDetails(){

        getContentPane().setBackground(new Color(210,252,218));

        JLabel heading = new JLabel("Search By Roll Number");
        heading.setBounds(20,20,150,20);
        add(heading);

        //agar kisi student ko search krna h database ke andr se toh use search krne k liye hame ek choice variable declare krna pdega
        //inshort ye ek dropdown h jo hamare Database se coonected rhega students ko roll no se search krne k liye
        choice = new Choice();
        choice.setBounds(180,20,150,20);
        add(choice);

        try {
            connection c = new connection();
            //ResultSet m jo hmara result aata h vo store hota h --OR--
            //Jab hame table k andr se data ko nikalna hota h toh ham use krte hai ""execute Query""
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM Student");
            //iske baad jo apna data nikal k aay h vo resultSet ke andar store ho jayega
            //toh apnko uss data ko choice ke andr bhi store karana hai toh uske liye
            while(resultSet.next()){
                //isko likhne k bdd jo bhi data hamare rollno- DB m hai vo jake set ho jayega choice m
                choice.add(resultSet.getString("rollno"));
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }

        table = new JTable();
        try{
            connection c = new connection();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM Student");
            //jo data hamare DB se nikal k aarha h vo store ho jayega table m
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e){
            e.printStackTrace();
        }

        //iska use isliye kia h jese ki agar data kisi area koexceed kr jata h toh vo exceed na kare
        //In this case agar koi text bada h toh vo table k bahar bhi jaa skta h toh vo bahar na jaye isliye isko use kia h
        JScrollPane js = new JScrollPane(table);
        js.setBounds(0,100,900,600);
        add(js);

        search = new JButton("Search");
        search.setBounds(20,70,80,20);
        search.addActionListener(this);
        add(search);

        print = new JButton("Print");
        print.setBounds(120,70,80,20);
        print.addActionListener(this);
        add(print);

        add = new JButton("Add");
        add.setBounds(220,70,80,20);
        add.addActionListener(this);
        add(add);

        update = new JButton("Update");
        update.setBounds(320,70,80,20);
        update.addActionListener(this);
        add(update);

        cancel = new JButton("Cancel");
        cancel.setBounds(420,70,80,20);
        cancel.addActionListener(this);
        add(cancel);

        setLayout(null);
        setSize(900,700);
        setLocation(300,100);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == search){
            String q = "SELECT * FROM Student WHERE rollno = '"+choice.getSelectedItem()+"' ";
            try{
                connection c =new connection();
                //ab jo choice select hogi vo store ho jayegi resultset m
                ResultSet resultSet = c.statement.executeQuery(q);
                // ab usko table pr show krna h OR----> jo bhi search k acc data search hua h vo store hoga table pe
                table.setModel(DbUtils.resultSetToTableModel(resultSet));
            }catch (Exception E){
                E.printStackTrace();
            }
        } else if (e.getSource() == print) {
            try {
                table.print();
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (e.getSource()==add) {
            try{
                setVisible(false);
                new AddStudent();
            }catch (Exception E){
                E.printStackTrace();
            }
        } else if (e.getSource()==update) {


        }
        else {
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new StudentDetails();
    }
}
