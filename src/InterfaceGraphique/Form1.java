package InterfaceGraphique;

import javax.swing.*;
import java.awt.*;

public class Form1  extends JFrame {

    //constructeur
    public Form1(){
        this.setTitle("ma premiere fenetre");
        this.setSize(300,400);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //les variables de classe s'ecrivent en majuscule
        this.setResizable(false);
        JPanel pan=new JPanel();
//        pan.setLayout(new  BorderLayout());
        this.setContentPane(pan);
//        JButton bouton1=new JButton("envoyer");
//        JButton bouton2=new JButton();
//        bouton2.setText("annuler");
//        pan.add(bouton1,BorderLayout.NORTH);
//        pan.add(bouton2,BorderLayout.SOUTH);
        Font police=new Font("Tawoma", Font.BOLD,20);
        JLabel lnom= new JLabel("nom");
        lnom.setFont(police);
        JTextField textField=new JTextField(20);
        pan.add(lnom);
        pan.add(textField);


        this.setVisible(true);

    }
}
