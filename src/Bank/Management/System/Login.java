package Bank.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Login extends JFrame implements ActionListener {
    JButton clear, register,loginBut;
    JTextField cardTextNo;
    JPasswordField pinField;
    Login(){
        setTitle("TELLER PROJECT");
        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);
        label.setBounds(70,10,100,100);
        add(label);

        JLabel text = new JLabel("Welcome check this out ");

        getContentPane().setBackground(Color.WHITE);
        text.setFont(new Font("Times New Roman",Font.BOLD,30));
        text.setBounds(200,40,400,40);
        add(text);


        JLabel cardNo = new JLabel("Enter Card No.");
        cardNo.setBounds(120,150,150,40);
        cardNo.setFont(new Font("Times New Roman",Font.PLAIN,14));

        add(cardNo);



         cardTextNo= new JTextField();
        cardTextNo.setBounds(300,150,250,30);
        add(cardTextNo);


        JLabel pin = new JLabel("Enter Pin.");
        pin.setBounds(120,200,150,40);
        pin.setFont(new Font("Times New Roman",Font.PLAIN,14));
        add(pin);


         pinField = new JPasswordField();
        pinField.setBounds(300,200,250,30);
        add(pinField);

         loginBut = new JButton("Log In");
        loginBut.setBounds(300,300,100,40);
        loginBut.setBackground(Color.BLACK);
        loginBut.setForeground(Color.WHITE);
        loginBut.setFont(new Font("Times New Roman", Font.PLAIN,14));
        loginBut.addActionListener(this);
        add(loginBut);


         clear= new JButton("Clear");
        clear.setBounds(450,300,100,40);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.setFont(new Font("Times New Roman", Font.PLAIN,14));
        clear.addActionListener(this);
        add(clear);



         register= new JButton("Register");
        register.setBounds(300,350,250,40);
        register.setBackground(Color.BLACK);
        register.setForeground(Color.WHITE);
        register.setFont(new Font("Times New Roman", Font.PLAIN,14));
        register.addActionListener(this);
        add(register);



        setSize(800,480);
        setVisible(true);
        setLocation(350,200);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== clear){
            cardTextNo.setText("");
            pinField.setText("");
        }else if(ae.getSource()==loginBut){

        }else if(ae.getSource()==register){
            setVisible(false);
            new SignUpOne().setVisible(true);
        }
    }

    public static void main(String [] args){
        new Login();
    }
}
