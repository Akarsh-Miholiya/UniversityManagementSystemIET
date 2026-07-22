package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class main_class extends JFrame implements ActionListener {
    main_class(){

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/third.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1540,750,Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        add(img);

        //To add MenuBar
        JMenuBar mb = new JMenuBar();
        //bhot saare section honge to code bht jyda hojyega so for identifying code for each section

        //new information section

        JMenu newInfo = new JMenu("New Information");
        newInfo.setForeground(Color.BLACK);
        mb.add(newInfo);//add krta h section ko menubar pe

        JMenuItem FacultyInfo = new JMenuItem("New Faculty Information");
        FacultyInfo.setBackground(Color.WHITE);
        FacultyInfo.addActionListener(this);
        newInfo.add(FacultyInfo);

        JMenuItem StudentInfo = new JMenuItem("New Student Information");
        StudentInfo.setBackground(Color.WHITE);
        StudentInfo.addActionListener(this);
        newInfo.add(StudentInfo);

        //Details section

        JMenu details = new JMenu("View Details");
        details.setForeground(Color.BLACK);
        mb.add(details);

        JMenuItem FacultyDetail = new JMenuItem("View Faculty Detail");
        FacultyDetail.setBackground(Color.WHITE);
        FacultyDetail.addActionListener(this);
        details.add(FacultyDetail);

        JMenuItem StudentDetail = new JMenuItem("View Student Detail");
        StudentDetail.setBackground(Color.WHITE);
        StudentDetail.addActionListener(this);
        details.add(StudentDetail);

        //Leave Section

        JMenu Leave = new JMenu("Apply Leave");
        Leave.setForeground(Color.BLACK);
        mb.add(Leave);

        JMenuItem facultyLeave = new JMenuItem("Apply Faculty Leave");
        facultyLeave.setBackground(Color.WHITE);
        facultyLeave.addActionListener(this);
        Leave.add(facultyLeave);

        JMenuItem studentLeave = new JMenuItem("Apply Student Leave");
        studentLeave.setBackground(Color.WHITE);
        studentLeave.addActionListener(this);
        Leave.add(studentLeave);

        //Leave Section

        JMenu LeaveDetails = new JMenu("Leave Details");
        Leave.setForeground(Color.BLACK);
        mb.add(LeaveDetails);

        JMenuItem facultyLeaveDetails = new JMenuItem("Faculty Leave Details");
        facultyLeaveDetails.setBackground(Color.WHITE);
        facultyLeaveDetails.addActionListener(this);
        LeaveDetails.add(facultyLeaveDetails);

        JMenuItem studentLeaveDetails = new JMenuItem("Student Leave Details");
        studentLeaveDetails.setBackground(Color.WHITE);
        studentLeaveDetails.addActionListener(this);
        LeaveDetails.add(studentLeaveDetails);

        //Exam section

        JMenu exam = new JMenu("Examination");
        exam.setForeground(Color.BLACK);
        mb.add(exam);

        JMenuItem examDetails = new JMenuItem("Examination Result");
        examDetails.setBackground(Color.WHITE);
        examDetails.addActionListener(this);
        exam.add(examDetails);

        JMenuItem enterMarks = new JMenuItem("Enter Marks");
        enterMarks.setBackground(Color.WHITE);
        enterMarks.addActionListener(this);
        exam.add(enterMarks);

        //Update Information

        JMenu updateInfo = new JMenu("Update Details");
        updateInfo.setForeground(Color.BLACK);
        mb.add(updateInfo);

        JMenuItem facultyInfo = new JMenuItem("Update Faculty Details");
        facultyInfo.setBackground(Color.WHITE);
        facultyInfo.addActionListener(this);
        updateInfo.add(facultyInfo);

        JMenuItem studentInfo = new JMenuItem("Update Student Details");
        studentInfo.setBackground(Color.WHITE);
        studentInfo.addActionListener(this);
        updateInfo.add(studentInfo);

        //fee section

        JMenu fee = new JMenu("Fee Details");
        fee.setForeground(Color.BLACK);
        mb.add(fee);

        JMenuItem feestructure = new JMenuItem("Fee Structure");
        feestructure.setBackground(Color.WHITE);
        feestructure.addActionListener(this);
        fee.add(feestructure);

        JMenuItem feeForm = new JMenuItem("Student Fee Form");
        feeForm.setBackground(Color.WHITE);
        feeForm.addActionListener(this);
        fee.add(feeForm);

        //utility section

        JMenu utility = new JMenu("Utility");
        utility.setForeground(Color.BLACK);
        mb.add(utility);

        JMenuItem calculator = new JMenuItem("Calculator");
        calculator.setBackground(Color.WHITE);
        calculator.addActionListener(this);
        utility.add(calculator);

        JMenuItem Notepad = new JMenuItem("Notepad");
        Notepad.setBackground(Color.WHITE);
        Notepad.addActionListener(this);
        utility.add(Notepad);

        //about
        JMenu about = new JMenu("About");
        about.setForeground(Color.BLACK);
        mb.add(about);

        JMenuItem About = new JMenuItem("About");
        About.setBackground(Color.WHITE);
        About.addActionListener(this);
        about.add(About);

        //Exit Section

        JMenu exit = new JMenu("Exit");
        exit.setForeground(Color.BLACK);
        mb.add(exit);

        JMenuItem Exit = new JMenuItem("Exit");
        Exit.setBackground(Color.WHITE);
        Exit.addActionListener(this);
        exit.add(Exit);


        setJMenuBar(mb);//isko set krne ke baad hi menubar or uske item frame pr show krege

        setSize(1540,850);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String sm = e.getActionCommand();
        if (sm.equals("Exit")){
            System.exit(15);
        } else if (sm.equals("Calculator")) {
            try{
                Runtime.getRuntime().exec("calc.exe");
            }catch (Exception E){
                E.printStackTrace();
            }
        } else if (sm.equals("Notepad")) {
            try{
                Runtime.getRuntime().exec("notepad.exe");
            }catch(Exception E){
                E.printStackTrace();
            }
        } else if (sm.equals("New Faculty Information")) {
            new AddFaculty();
        } else if (sm.equals("New Student Information")) {
            new AddStudent();
        } else if (sm.equals("View Faculty Detail")) {
            new TeacherDetails();
        } else if (sm.equals("View Student Detail")) {
            new StudentDetails();
        } else if (sm.equals("Apply Faculty Leave")) {
            new TeacherLeave();
        } else if (sm.equals("Apply Student Leave")) {
            new StudentLeave();
        } else if (sm.equals("Faculty Leave Details")) {
            new TeacherLeaveDetails();
        } else if (sm.equals("Student Leave Details")) {
            new StudentLeaveDetails();
        } else if (sm.equals("Examination Result")) {
            new ExaminatioDetails();
        } else if (sm.equals("Enter Marks")) {
            new EnterMarks();
        } else if (sm.equals("Update Faculty Details")) {
            new UpateTeaherDetails();
        } else if (sm.equals("Update Student Details")) {
            new UpdateStuentDetails();
        } else if (sm.equals("Fee Structure")) {
            new FeeStructure();
        } else if (sm.equals("Student Fee Form")) {
            new StudentFeeForm();
        } else if (sm.equals("About")) {
            new About();
        }
    }

    public static void main(String[] args) {
        new main_class();
    }
}
