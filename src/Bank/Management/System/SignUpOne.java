package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;


public class SignUpOne extends JFrame implements ActionListener {


    long random;
    JTextField nameField,fNameField,emailField,addressField,cityField,stateField,pinField;
    JLabel phoneNumber,pinCode,state,city,address, marital, formNo,personalDetails,name,fName,dob,gender,email;
    JSpinner dateSpinner;
    JRadioButton male, female, other, married, unmarried;
    JButton next;
    SignUpOne(){
        setLayout(null);
        setSize(850,800);
        setLocation(350,10);



        SpinnerDateModel model=new SpinnerDateModel();
         dateSpinner=new JSpinner(model);
        dateSpinner.setBounds(300,220,400,30);

        JSpinner.DateEditor editor=new JSpinner.DateEditor(dateSpinner,"dd/MM/yyyy");
        dateSpinner.setEditor(editor);

        add(dateSpinner);


        Random ran = new Random();
         random=Math.abs((ran.nextLong()%9000L)+1000L);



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

         nameField = new JTextField();
        nameField.setBounds(300,140,400,30);
        add(nameField);


        fName = new JLabel("Father's Name:");
        fName.setBounds(140,180,150,30);
        fName.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(fName);


         fNameField = new JTextField();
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

         male = new JRadioButton("Male");
        male.setBounds(300,260,120,30);
        male.setBackground(Color.WHITE);
        add(male);

         female = new JRadioButton("Female");
        female.setBounds(420,260,120,30);
        female.setBackground(Color.WHITE);
        add(female);


         other = new JRadioButton("Other");
        other.setBounds(540,260,120,30);
        other.setBackground(Color.WHITE);
        add(other);


        ButtonGroup genderGroup=new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        genderGroup.add(other);




        email = new JLabel("Email:");
        email.setBounds(140,300,150,30);
        email.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(email);

         emailField = new JTextField();
        emailField.setBounds(300,300,400,30);
        add(emailField);


        marital = new JLabel("Marital Status:");
        marital.setBounds(140,340,150,30);
         marital.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(marital);



         married = new JRadioButton("Married");
        married.setBounds(300,340,120,30);
        married.setBackground(Color.WHITE);
        add(married);

         unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(420,340,120,30);
        unmarried.setBackground(Color.WHITE);
        add(unmarried);





        ButtonGroup marriedGroup=new ButtonGroup();
        marriedGroup.add(married);
        marriedGroup.add(unmarried);


        address = new JLabel("Address:");
        address.setBounds(140,380,150,30);
        address.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(address);


         addressField = new JTextField();
        addressField.setBounds(300,380,400,30);
        add(addressField);



        city = new JLabel("city:");
        city.setBounds(140,420,150,30);
        city.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(city);


         cityField = new JTextField();
        cityField.setBounds(300,420,400,30);
        add(cityField);

        state = new JLabel("state:");
        state.setBounds(140,460,150,30);
        state.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(state);

         stateField = new JTextField();
        stateField.setBounds(300,460,400,30);
        add(stateField);


        pinCode = new JLabel("PinCode:");
        pinCode.setBounds(140,500,150,30);
        pinCode.setFont(new Font("Times New Roman",Font.PLAIN,16));
        add(pinCode);


         pinField = new JTextField();
        pinField.setBounds(300,500,400,30);
        add(pinField);

         next  = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground((Color.WHITE));
        next.setFont(new Font("Times New Roman",Font.PLAIN,16));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);


        getContentPane().setBackground(Color.WHITE);

        phoneNumber=new JLabel("Enter Your Phone no.");
        setVisible(true);

    }


    void clearForm(){
        nameField.setText("");
        fNameField.setText("");
        emailField.setText("");
        addressField.setText("");
        cityField.setText("");
        stateField.setText("");
        pinField.setText("");

        // Reset date to current date
        dateSpinner.setValue(new java.util.Date());

        // Clear radio buttons
        male.setSelected(false);
        female.setSelected(false);
        other.setSelected(false);

        married.setSelected(false);
        unmarried.setSelected(false);

    }

    public void actionPerformed(ActionEvent ae){
        String formno=""+random;
        String name = nameField.getText();
        String fname=fNameField.getText();
        java.util.Date selectedDate = (java.util.Date) dateSpinner.getValue();
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
        String dob = sdf.format(selectedDate);
        String genderr=null;
        if(male.isSelected()){
            genderr="Male";
        }else if(female.isSelected()){
            genderr="Female";
        }else if(other.isSelected()){
            genderr="Other";
        }
        String email = emailField.getText();
        String maritalStatus  = null;
        if(married.isSelected()){
            maritalStatus="Married";
        }else if(unmarried.isSelected()){
            maritalStatus="Unmarried";
        }

        String address=addressField.getText();
        String city  =cityField.getText();
        String state = stateField.getText();
        String pin = pinField.getText();

        try{
            if(name.isEmpty()){
                JOptionPane.showMessageDialog(null, "Name is required");
            }else{
                ConDB c = new ConDB();
                String query = "INSERT INTO signup VALUES('" + formno + "','" + name + "','" + fname + "','" + dob + "','" + genderr + "','" + email + "','" + maritalStatus + "','" + address + "','" + city + "','" + state + "','" + pin + "')";
                c.s.executeUpdate(query);
                System.out.println("Inserted!");
                clearForm();

            }
        }catch(Exception e){
            System.out.println(e);
        }


    }






    public static void main(String [] args){
        new SignUpOne();
    }
}
