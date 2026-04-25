package Bank.Management.System;


import java.sql.*;



public class ConDB {

    Connection c ;
    Statement s;
    public ConDB(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            c=DriverManager.getConnection("jdbc:mysql:///bankmanagement","root","ikk9mm444");
            s=c.createStatement();
        }catch(Exception e){
            System.out.println(e);
        }
    }

}
