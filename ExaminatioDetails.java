package university.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;

public class ExaminatioDetails extends JFrame implements ActionListener {

    JTextField search;

    JTable table;

    JButton result,back;
    ExaminatioDetails(){

        getContentPane().setBackground(new Color(241,252,210));

        JLabel check = new JLabel("Check Result");
        check.setBounds(350,15,400,50);
        check.setFont(new Font("Tahoma",Font.BOLD,25));
        add(check);

        search = new JTextField();
        search.setBounds(80,90,200,30);
        search.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(search);

       result = new JButton("Result");
       result.setBounds(300,90,120,30);
       result.setBackground(Color.BLACK);
       result.setForeground(Color.WHITE);
       result.addActionListener(this);
       add(result);

        back = new JButton("Back");
        back.setBounds(440,90,120,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0,130,1000,310);
        add(scrollPane);

        try {
            connection c = new connection();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM Student");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e){
            e.printStackTrace();
        }

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                search.setText(table.getModel().getValueAt(row,2).toString());
            }
        });

        setSize(1000,475);
        setLocation(300,100);
        setLayout(null);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==result){
            setVisible(false);
            new Marks(search.getText());
        }
        else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new ExaminatioDetails();
    }
}
