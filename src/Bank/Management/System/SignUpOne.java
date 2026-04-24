package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.util.Random;


public class SignUpOne extends JFrame {

    JLabel phoneNumber,pinCode,state,city,address, marital, formNo,personalDetails,name,fName,dob,gender,email;
    SignUpOne(){
        setLayout(null);
        setSize(850,800);
        setLocation(350,10);



        SpinnerDateModel model=new SpinnerDateModel();
        JSpinner dateSpinner=new JSpinner(model);
        dateSpinner.setBounds(300,220,400,30);

        JSpinner.DateEditor editor=new JSpinner.DateEditor(dateSpinner,"dd/MM/yyyy");
        dateSpinner.setEditor(editor);

        add(dateSpinner);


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
        nameField.setBounds(300,140,400,30);
        add(nameField);


        fName = new JLabel("Father's Name:");
        fName.setBounds(140,180,150,30);
        fName.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(fName);


        JTextField fNameField = new JTextField();
        fNameField.setBounds(300,190,400,30);
        add(fNameField);



        dob = new JLabel("Date of Birth:");
        dob.setBounds(140,220,150,30);
        dob.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(dob);




        gender = new JLabel("Gender:");
        gender.setBounds(140,260,150,30);
        gender.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(gender);

        email = new JLabel("Email:");
        email.setBounds(140,300,150,30);
        email.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(email);

        JTextField emailField = new JTextField();
        emailField.setBounds(300,300,400,30);
        add(emailField);


        marital = new JLabel("Marital Status:");
        marital.setBounds(140,340,150,30);
         marital.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(marital);

        address = new JLabel("Address:");
        address.setBounds(140,380,150,30);
        address.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(address);


        JTextField addressField = new JTextField();
        addressField.setBounds(300,380,400,30);
        add(addressField);



        city = new JLabel("city:");
        city.setBounds(140,420,150,30);
        city.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(city);


        JTextField cityField = new JTextField();
        cityField.setBounds(300,420,400,30);
        add(cityField);

        state = new JLabel("state:");
        state.setBounds(140,460,150,30);
        state.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(state);

        JTextField stateField = new JTextField();
        stateField.setBounds(300,460,400,30);
        add(stateField);


        pinCode = new JLabel("PinCode:");
        pinCode.setBounds(140,500,150,30);
        pinCode.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(pinCode);


        JTextField pinField = new JTextField();
        pinField.setBounds(300,500,400,30);
        add(pinField);


        getContentPane().setBackground(Color.WHITE);

        phoneNumber=new JLabel("Enter Your Phone no.");
        setVisible(true);

    }




    public static void main(String [] args){
        new SignUpOne();
    }
}
