package echecs;

import javax.swing.JFrame;

import java.awt.Dimension;

import javax.swing.JPanel;

import java.awt.Rectangle;

import javax.swing.BorderFactory;
import javax.swing.border.EtchedBorder;

import java.awt.*;

import javax.swing.*;

import java.awt.event.*;
import java.sql.SQLOutput;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

public class  FenetreJeu extends JFrame {
    private Echiquier e;        //echiquier
    private JLabel[][] tab;     //tableau de JLabels

    private JPanel panelControle = new JPanel();    // panel du haut
    private JPanel panelGrille = new JPanel();      // panel du bas (grille)
    GridLayout gridLayout1 = new GridLayout();

    private JButton boutonDebuter = new JButton();
    private JTextField champTexte = new JTextField();
    private JButton boutonReset = new JButton();

    private JPanel panelNoir, panelBlanc; // panels qu'on placera les pieces capturées

    public FenetreJeu() {   // constructeur appelle méthode JBInit
        try {
            jbInit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void jbInit() throws Exception {
        tab = new JLabel[8][8];   // création du tableau de JLabel
        e = new Echiquier();      // création de l'échiquier

        this.getContentPane().setLayout(null);
        this.setSize(new Dimension(800, 629));
        this.setTitle("Jeu d'Echecs");
        panelControle.setBounds(new Rectangle(5, 10, 550, 45));
        panelControle.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.RAISED));
        panelControle.setLayout(null);
        panelGrille.setBounds(new Rectangle(5, 65, 550, 465));
        panelGrille.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.RAISED));
        panelGrille.setLayout(gridLayout1);
        gridLayout1.setColumns(8);
        gridLayout1.setRows(8);
        this.getContentPane().add(panelGrille, null);
        panelControle.add(boutonReset, null);
        panelControle.add(champTexte, null);
        panelControle.add(boutonDebuter, null);
        this.getContentPane().add(panelControle, null);
        boutonDebuter.setBounds(new Rectangle(15, 10, 130, 25));
        boutonDebuter.setText("DEBUTER");
        champTexte.setBounds(new Rectangle(160, 10, 215, 25));
        boutonReset.setText("RESET");
        boutonReset.setBounds(new Rectangle(390, 10, 130, 25));

        // les écouteurs (listners)
        GestionnaireEvenement gest = new GestionnaireEvenement();
        boutonDebuter.addMouseListener(gest);
        boutonReset.addMouseListener(gest);
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                tab[i][j] = new JLabel();    // cr�ation du JLabel
                panelGrille.add(tab[i][j]);  // ajouter au Panel
                tab[i][j].setOpaque(true);
                tab[i][j].setHorizontalAlignment(SwingConstants.CENTER);  // pour que les pieces apparaissent au centre de la case
                tab[i][j].addMouseListener(gest);  // ajouter l'�couteur aux sources

                // 1. attribuer couleur aux JLabels
                if((i+j) % 2 == 0){
                    tab[i][j].setBackground(Color.lightGray);
                }else{
                    tab[i][j].setBackground(Color.darkGray);
                }
            }
        }

        //2. deux nouveaux panels pour les pièces capturées
        panelNoir = new JPanel(new FlowLayout());
        panelNoir.setBackground(new Color(5,5,5,160));
        panelNoir.setBounds(new Rectangle(572,65,100,465));
        panelNoir.setBorder(new LineBorder(new Color(0,0,0), 2, true));
        this.getContentPane().add(panelNoir);

      panelBlanc = new JPanel(new FlowLayout());
      panelBlanc.setBackground(new Color(250,250,250,160));
      panelBlanc.setBounds(new Rectangle(679,65,100,465));
      panelBlanc.setBorder(new LineBorder(new Color(0,0,0), 2, true));
      this.getContentPane().add(panelBlanc);
    }
    // classe interne privée pour la gestion d'évènements
    private class GestionnaireEvenement extends MouseAdapter {

        Piece pieceTampon;
        Piece pieceEnlevee;
        ImageIcon iconeTampon;
        int ligneClic;
        int colonneClic;
        Position depart, arrivee;
        Couleur couleurControle = Couleur.BLANC;

        public void cleanPanel(JPanel panel){
            Component[] components = panel.getComponents();
            for (int i = components.length - 1; i >= 0; i--) {
                if (components[i] instanceof JLabel) {
                    panel.remove(i);
                }
            }
            // Indispensable pour mettre à jour l'affichage
            panel.revalidate();
            panel.repaint();
        }
        public void mouseReleased(MouseEvent eve) {
            // si on clique sur le bouton débuter
            if (eve.getSource() == boutonDebuter) {
                // 3.quoi faire ?
                e.debuter();

                tab[0][0].setIcon(new ImageIcon("Icones\\Icones\\TN.gif"));
                tab[0][7].setIcon(new ImageIcon("Icones\\Icones\\TN.gif"));

                tab[7][0].setIcon(new ImageIcon("Icones\\Icones\\TB.gif"));
                tab[7][7].setIcon(new ImageIcon("Icones\\Icones\\TB.gif"));

                tab[0][1].setIcon(new ImageIcon("Icones\\Icones\\CN.gif"));
                tab[0][6].setIcon(new ImageIcon("Icones\\Icones\\CN.gif"));

                tab[7][1].setIcon(new ImageIcon("Icones\\Icones\\CB.gif"));
                tab[7][6].setIcon(new ImageIcon("Icones\\Icones\\CB.gif"));

                tab[0][2].setIcon(new ImageIcon("Icones\\Icones\\FN.gif"));
                tab[0][5].setIcon(new ImageIcon("Icones\\Icones\\FN.gif"));

                tab[7][2].setIcon(new ImageIcon("Icones\\Icones\\FB.gif"));
                tab[7][5].setIcon(new ImageIcon("Icones\\Icones\\FB.gif"));

                tab[0][3].setIcon(new ImageIcon("Icones\\Icones\\RN.gif"));
                tab[7][3].setIcon(new ImageIcon("Icones\\Icones\\RB.gif"));

                tab[0][4].setIcon(new ImageIcon("Icones\\Icones\\DN.gif"));
                tab[7][4].setIcon(new ImageIcon("Icones\\Icones\\DB.gif"));

                for(int i = 1; i <= 1; i++){
                    for(int j = 0; j < 8; j++){
                        tab[i][j].setIcon(new ImageIcon("Icones\\Icones\\PN.gif"));
                    }
                }

                for(int i = 6; i <= 6; i++){
                    for(int j = 0; j < 8; j++){
                        tab[i][j].setIcon(new ImageIcon("Icones\\Icones\\PB.gif"));
                    }
                }

                for(int i = 2; i<=5; i++){
                    for(int j = 0; j < 8; j++){
                        tab[i][j].setIcon(null);
                    }
                }

                // attribuer les icones aux JLabels
                champTexte.setText("C'est aux " + couleurControle.toString().toLowerCase() + "s à jouer ");
                System.out.println("Bouton débuter");
                System.out.println(e);
            }

            // si on clique sur le bouton reset
            else if (eve.getSource() == boutonReset) {
                System.out.println("Bouton reset");
                for(int i =0; i <8; i++){
                    for(int j =0; j<8; j++){
                        tab[i][j].setIcon(null);
                    }
                }
                cleanPanel(panelBlanc);
                cleanPanel(panelNoir);
                couleurControle = Couleur.BLANC;
                //4. votre travail
            } else { // donc on a cliqué sur un JLabel
                for (int i = 0; i < 8; i++) {
                    for (int j = 0; j < 8; j++) {
                        if (eve.getSource() == tab[i][j]) {
                            ligneClic = i;
                            colonneClic = j;
                            System.out.println("clic(" + i + "," + j + ")");
//                            System.out.println(e.getCase(i,j).getPiece());
                        }
                    }
                }
                //5. votre travail

                //CAS 1
                if(e.getCase(ligneClic, colonneClic).caseOccupeeParCouleur(couleurControle) && pieceTampon == null){
                    //initialiser position départ
                    depart = new Position(ligneClic,colonneClic);
                    //prendre l'icêne et la mettre dans le tampon, prendre la piece et la mettre dans le tampon
                    iconeTampon = (ImageIcon) tab[ligneClic][colonneClic].getIcon();
                    pieceTampon = e.getCase(ligneClic,colonneClic).getPiece();
                    //retirer l'icône à sa position de départ
                    tab[ligneClic][colonneClic].setIcon(null);
                }
                //CAS 2
                else if(!e.getCase(ligneClic,colonneClic).caseOccupee() && pieceTampon != null) {
                    //initialiser la position d'arrivée
                    arrivee = new Position(ligneClic, colonneClic);

                    if (e.getCase(depart.getLigne(), depart.getColonne()).getPiece().estValide(depart, arrivee)) {
                        if (e.cheminPossible(depart, arrivee)) {
                            e.getCase(ligneClic, colonneClic).setPiece(pieceTampon);
                            e.getCase(depart.getLigne(), depart.getColonne()).retirerPiece();
                            pieceTampon = null;
                            tab[ligneClic][colonneClic].setIcon(iconeTampon);

                            if (couleurControle == Couleur.BLANC){
                                couleurControle = Couleur.NOIR;
                                champTexte.setText("C'est aux " + couleurControle.toString().toLowerCase() + "s à jouer ");
                            }else {
                                couleurControle = Couleur.BLANC;
                                champTexte.setText("C'est aux " + couleurControle.toString().toLowerCase() + "s à jouer ");
                            }
                        }
                    }
                }
                //gestion du déplacement sur place
                else if (e.getCase(ligneClic,colonneClic).caseOccupeeParCouleur(couleurControle) && pieceTampon != null) {
                    arrivee = new Position(ligneClic, colonneClic);
                    if (arrivee.equals(depart)){
                        tab[ligneClic][colonneClic].setIcon(iconeTampon);
                        e.getCase(ligneClic, colonneClic).setPiece(pieceTampon);
                        pieceTampon = null;
                        tab[ligneClic][colonneClic].setIcon(iconeTampon);
                    }
                    if (couleurControle == Couleur.BLANC){
                        couleurControle = Couleur.NOIR;
                        champTexte.setText("C'est aux " + couleurControle.toString().toLowerCase() + "s à jouer ");
                    }else {
                        couleurControle = Couleur.BLANC;
                        champTexte.setText("C'est aux " + couleurControle.toString().toLowerCase() + "s à jouer ");
                    }
                }
                //CAS 3
                else if(e.getCase(ligneClic,colonneClic).caseOccupee() && pieceTampon != null){
                    arrivee = new Position(ligneClic, colonneClic);
                    //CAS 3 A
                   if(e.getCase(depart.getLigne(),depart.getColonne()).getPiece().estValide(depart,arrivee)){
                        if(e.cheminPossible(depart,arrivee)){
                            pieceEnlevee = e.getCase(ligneClic,colonneClic).getPiece();

                            if(!depart.equals(arrivee)){
                                if(e.getCase(ligneClic,colonneClic).getPiece().getCouleur() == Couleur.BLANC){
                                    panelBlanc.add(new JLabel(tab[ligneClic][colonneClic].getIcon()));
                                }else{
                                    panelNoir.add(new JLabel(tab[ligneClic][colonneClic].getIcon()));
                                }

                                tab[ligneClic][colonneClic].setIcon(iconeTampon);

                                e.getCase(ligneClic, colonneClic).setPiece(pieceTampon);
                                e.getCase(depart.getLigne(), depart.getColonne()).retirerPiece();
                                pieceTampon = null;
                            }
                            if(pieceEnlevee instanceof Roi){
                                champTexte.setText("Echecs et Mat...");
                                
                            }
                            if (couleurControle == Couleur.BLANC){
                                couleurControle = Couleur.NOIR;
                                champTexte.setText("C'est aux " + couleurControle.toString().toLowerCase() + "s à jouer ");
                            }else {
                                couleurControle = Couleur.BLANC;
                                champTexte.setText("C'est aux " + couleurControle.toString().toLowerCase() + "s à jouer ");
                            }
                        }

                   }
                   //CAS 3 B
                   else if(e.getCase(depart.getLigne(),depart.getColonne()).getPiece() instanceof  Pion
                        && e.captureParUnPionPossible(depart,arrivee)){
                       pieceEnlevee = e.getCase(ligneClic,colonneClic).getPiece();

                       if(!depart.equals(arrivee)){
                           if(pieceEnlevee.getCouleur() == Couleur.BLANC){
                               panelBlanc.add(new JLabel(tab[ligneClic][colonneClic].getIcon()));
                           }else{
                               panelNoir.add(new JLabel(tab[ligneClic][colonneClic].getIcon()));
                           }
                           tab[ligneClic][colonneClic].setIcon(iconeTampon);

                           e.getCase(ligneClic, colonneClic).setPiece(pieceTampon);
                           e.getCase(depart.getLigne(), depart.getColonne()).retirerPiece();
                           pieceTampon = null;
                       }
                       if (couleurControle == Couleur.BLANC){
                           couleurControle = Couleur.NOIR;
                           champTexte.setText("C'est aux " + couleurControle.toString().toLowerCase() + "s à jouer ");
                       }else {
                           couleurControle = Couleur.BLANC;
                           champTexte.setText("C'est aux " + couleurControle.toString().toLowerCase() + "s à jouer ");
                       }
                   }

                }
                //CAS 4
                else if(!e.getCase(ligneClic,colonneClic).caseOccupee() && pieceTampon == null) {
                    tab[depart.getLigne()][depart.getColonne()].setIcon(iconeTampon);
                    e.getCase(depart.getLigne(),depart.getColonne()).setPiece(pieceTampon);
                    if (couleurControle == Couleur.BLANC){
                        couleurControle = Couleur.BLANC;
                        champTexte.setText("C'est aux " + couleurControle.toString().toLowerCase() + "s à jouer ");
                    }else {
                        couleurControle = Couleur.NOIR;
                        champTexte.setText("C'est aux " + couleurControle.toString().toLowerCase() + "s à jouer ");
                    }
                    pieceTampon = null;
                }


                System.out.println(e);
            } // du grand else
            SwingUtilities.updateComponentTreeUI(FenetreJeu.this);
        } // de la méthode mouseReleased

    } // de la classe de gestion


    // main pour pouvoir exécuter l'interface graphique
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
        } catch (Throwable e) {
            e.printStackTrace();
        }
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    FenetreJeu frame = new FenetreJeu();
                    frame.setVisible(true);
                    frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}