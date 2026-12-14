/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mastermind.ihm;
import javax.swing.*;
import mastermind.modele.*;

/**
 *
 * @author julie
 */
public class MainGraphique {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     // Création d'une partie avec le secret RBRV
        Partie partie = new Partie(new Combinaison("RBRV"));

        // On propose JJOO
        partie.proposer("JJOO");

        // Création de deux lignes graphiques
        LigneGraphique ligne1 = new LigneGraphique(1);
        LigneGraphique ligne2 = new LigneGraphique(2);

        // Affichage de la première tentative
        ligne1.afficher(partie.getEssai(0));

        // Affichage d'une ligne vide
        ligne2.afficher(null);

        // Regroupement des deux lignes
        JPanel panneau = new JPanel();
        panneau.setLayout(new BoxLayout(panneau, BoxLayout.Y_AXIS));

        panneau.add(ligne1);
        panneau.add(ligne2);

        JOptionPane.showMessageDialog(null, panneau);
    }
    }
    

