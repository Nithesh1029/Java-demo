package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class SignUpOne extends JFrame {

    JLabel phoneNumber, formNo,personalDetails,name,fName,dob;
    SignUpOne(){
        setLayout(null);
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);

        Random ran = new Random();
        long random=Math.abs((ran.nextLong()%9000L)+1000L);



        formNo = new JLabel("Form No:"+random);
        formNo.setFont(new Font("Times new Roman",Font.BOLD,20));
        formNo.setBounds(140,20,600,30);
        add(formNo);

        personalDetails=new JLabel("Page 1: Personal Details");
        personalDetails.setBounds(350,80,400,30);
        personalDetails.setFont(new Font("Times new Roman",Font.BOLD,28));
        add(personalDetails);




        name = new JLabel("Enter Name:");
        name.setBounds(140,140,150,20);
        name.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(name);

        JTextField nameField = new JTextField();
        nameField.setBounds(300,140,250,30);
        add(nameField);


        fName = new JLabel("Father's Name:");
        fName.setBounds(140,180,150,30);
        fName.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(fName);



        dob = new JLabel("Date of Birth:");
        dob.setBounds(140,220,150,30);
        dob.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(dob);



        getContentPane().setBackground(Color.WHITE);

        phoneNumber=new JLabel("Enter Your Phone no.");

    }




    public static void main(String [] args){
        new SignUpOne();
    }
}
