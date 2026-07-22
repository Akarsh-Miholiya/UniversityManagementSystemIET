package university.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class connection {

    //variable declare
    Connection connection;
    Statement statement;

    connection(){
            try{                                                      // JAR FILE- used to connect mySQL with javaCode
                Class.forName("com.mysql.cj.jdbc.Driver");  //Import JAR file,agar nhi import krayege toh code kahi na kahi error fekega
                connection = DriverManager.getConnection("jdbc:mysql:///universityManagement","root","Akarsh@03");
                //now our database is connected to project
                statement = connection.createStatement();

            }catch (Exception e){
                e.printStackTrace();
            }
    }

}
