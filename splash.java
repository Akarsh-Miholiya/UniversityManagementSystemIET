package university.management.system;

import javax.swing.*;
import java.awt.*;
//JFrame- jo frame show hote h vo JFrame ki vjh se hote h isliye hame apni class ko JFrame se extend krana pdta h
public class splash extends JFrame implements Runnable {

    //Thread ko runkrwane ke liye hame apni class ko IMPLEMENT KRWANA PDTA H RUNNABLE SE
    Thread t;
    splash(){

        //TO ADD IMAGE IN PROG
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/first.png"));

        //TO SET/SCALE IMAGE
        Image i2 = i1.getImage().getScaledInstance(1000,700,Image.SCALE_DEFAULT);

        //ISS IMAGE KO VAPAS IMAGEICON M CONVERT KRNA PADEGA
        ImageIcon i3 = new ImageIcon(i2);

        //image ko direct frame pr add nhi krwa skte,toh ham use krege JLabel ka
        //JLabel is used for showing text on a frame
        JLabel img = new JLabel(i3);
        add(img);

        //to start thread , thread ko bhi start krna pdta h
        t= new Thread(this);
        t.start();

        //By default frame ki visibility hidden rhti h toh to visible our frame we have to setvibisile-true
        setVisible(true);

        //code for animated screen which will open for 7sec
        int x =1;
        for (int i=2;i<600;i+=4,x+=1){
            setLocation(600-((i+x)/2),350-(i/2));
            setSize(i+3*x,i+x/2);
            try{
                Thread.sleep(10);
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    }

    //7sec tak hamari screen/icon open rhegi or uske baad automatic login page open hoga - thread and this fun use
    public void run(){
        try{
            Thread.sleep(7000);
            setVisible(false);
            //After 7sec hold we have to open login page,to open that we add our login class
            new Login();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new splash(); //obj to call constructor
    }
}
