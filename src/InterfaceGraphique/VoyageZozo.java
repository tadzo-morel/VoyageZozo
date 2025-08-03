package InterfaceGraphique;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VoyageZozo extends JFrame {
    private  JLabel lNom,lSexe,lTaile,lCheveux,lUnite,lIcon;
    private JTextField tNom,tSexe,tTaille,tCheveux;
    private JRadioButton rTranche1,rTranche2,rTranche3,rTranche4;
    private  JButton bOK,bAnnuler;
    private JComboBox cCheuveux,cSexe;
    //declaration du conteneur
    public JPanel container=new JPanel();
    //constructeur
    public VoyageZozo(){
        this.setTitle("Ma fenetre ");//titre de la fenetre
        this.setSize(669,340);//largeur et hauteur de la fenetre
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//termine le processus l'orsqu'on clique sur la croix rouge
        this.setLocationRelativeTo(null);//positionne la fenetre au centre
//        this.setLocation(40,20);//permet de positionner ma fenetre  a une position precise
        this.setResizable(false);//empeche le redimentionnement de la fenetre
        this.setContentPane(container);//contient nos objet ou outils
        initComportement();
        this.setVisible(true);//rend la fenetre visible
    }
    private void initComportement(){
        container.setLayout(new BorderLayout());
        JPanel paneNom=new JPanel();
        paneNom.setBackground(Color.white);
        paneNom.setPreferredSize(new Dimension(220,80));
        paneNom.setBorder(BorderFactory.createTitledBorder("Nom du Personnage"));
        lNom=new JLabel("Saisir un nom:");
        tNom=new JTextField();
        tNom.setPreferredSize(new Dimension(80,20));
        paneNom.add(lNom);
        paneNom.add(tNom);
        JPanel paneSexe=new JPanel();
        paneSexe.setBackground(Color.white);
        paneSexe.setPreferredSize(new Dimension(220,80));
        paneSexe.setBorder(BorderFactory.createTitledBorder("sexe du Personnage"));
        lSexe=new JLabel("sexe:");
        paneSexe.add(lSexe);
        cSexe=new JComboBox();
        cSexe.addItem("masculin");
        cSexe.addItem("feminin");
        paneSexe.add(cSexe);
        JPanel paneCentre=new JPanel();
        paneCentre.setBackground(Color.white);
        paneCentre.add(paneNom);
        paneCentre.add(paneSexe);
        JPanel panIcon=new JPanel();
        panIcon.setBackground(Color.white);
        Image image=new ImageIcon("images/zozor.png").getImage().getScaledInstance(180,248,Image.SCALE_SMOOTH);
        lIcon=new JLabel(new ImageIcon(image));
        panIcon.setPreferredSize(new Dimension(200,80));
        panIcon.add(lIcon);
        JPanel paneRadio=new JPanel();
        paneRadio.setBorder(BorderFactory.createTitledBorder("age du Personnage"));
        paneRadio.setPreferredSize(new Dimension(450,80));
        rTranche1=new JRadioButton("15-25 ans");
        rTranche2=new JRadioButton("26-35 ans");
        rTranche3=new JRadioButton("36-50 ans");
        rTranche4=new JRadioButton("+ de 50 ans");
        paneRadio.setBackground(Color.white);
        paneRadio.add(rTranche1);
        paneRadio.add(rTranche2);
        paneRadio.add(rTranche3);
        paneRadio.add(rTranche4);
        paneCentre.add(paneRadio);
        JPanel paneTaille=new JPanel();
        paneTaille.setBorder(BorderFactory.createTitledBorder("taille du Personnage"));
        paneTaille.setPreferredSize(new Dimension(220,80));
        paneTaille.setBackground(Color.white);
        lTaile=new JLabel("taille:");
        tTaille=new JTextField();
        tTaille.setPreferredSize(new Dimension(80,20));
        lUnite=new JLabel("cm");
        paneTaille.add(lTaile);
        paneTaille.add(tTaille);
        paneTaille.add(lUnite);
        paneCentre.add(paneTaille);
        JPanel paneCheveux=new JPanel();
        paneCheveux.setBorder(BorderFactory.createTitledBorder("taille du Personnage"));
        paneCheveux.setPreferredSize(new Dimension(220,80));
        paneCheveux.setBackground(Color.white);
        lCheveux=new JLabel("Cheveux");
        cCheuveux=new JComboBox();
        cCheuveux.addItem("blond");
        cCheuveux.addItem("roux");
        paneCheveux.add(lCheveux);
        paneCheveux.add(cCheuveux);
        paneCentre.add(paneCheveux);
        JPanel paneButton=new JPanel();
        bOK=new JButton("ok");
        bAnnuler=new JButton("Annuler");
        paneButton.add(bOK);
        paneButton.add(bAnnuler);
        container.add(paneButton,BorderLayout.SOUTH);
        container.add(paneCentre,BorderLayout.CENTER);
        container.add(panIcon,BorderLayout.WEST);
        bOK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                JOptionPane.showMessageDialog(paneNom,tNom.getText());
                JOptionPane.showMessageDialog(paneSexe,cSexe.getSelectedItem());
//                JOptionPane.showMessageDialog(pane,tNom.getText());
            }
        });
    }
//    private void ecouteEvenement(){
//
//    }


}
