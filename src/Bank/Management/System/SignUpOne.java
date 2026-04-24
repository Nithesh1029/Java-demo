package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class SignUpOne extends JFrame {

    JLabel phoneNumber, formNo,personalDetails;
    SignUpOne(){
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        Random ran = new Random();
        long random=Math.abs((ran.nextLong()%9000L)+1000L);



        formNo = new JLabel("Form No:"+random);
        formNo.setFont(new Font("Times new Roman",Font.BOLD,20));
        formNo.setBounds(140,20,600,30);
        add(formNo);

        personalDetails=new JLabel("Page 1: Personal Details");
        personalDetails.setBounds(370,80,400,30);
        formNo.setFont(new Font("Times new Roman",Font.BOLD,14));
        add(personalDetails);


        phoneNumber=new JLabel("Enter Your Phone no.");
    }




    public static void main(String [] args){
        new SignUpOne();
    }
}
