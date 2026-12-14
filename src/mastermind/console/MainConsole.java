/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mastermind.console;

import java.util.ArrayList;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Evaluateur;
import mastermind.modele.Resultat;
import mastermind.modele.*;
import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author julie
 */
public class MainConsole {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

    // Choisir le secret
    boolean demo = args.length > 0 && "-demo".equals(args[0]);

    Combinaison secret;

    if (demo) {
        secret = new Combinaison("RBRV");
    } else {
        secret = Combinaison.tirer(new Random());
    }

    // Créer la partie et le Scanner
    Partie partie = new Partie(secret);
    Scanner scanner = new Scanner(System.in);

    // Boucle principale du jeu
    while (true) {

        // Afficher le plateau
        afficherPlateau(partie);

        System.out.println("\nEssais utilisés : "
                + partie.getNombreEssais() + "/10");

        // Vérifier si la partie est terminée
        if (partie.estTerminee()) {

            if ("gagnee".equals(partie.getEtat())) {
                System.out.println("Bravo, vous avez gagné !");
            } else {
                System.out.println("Vous avez perdu !");
            }

            System.out.println("Secret : "
                    + partie.getSecretRevele());

            break;
        }

        // Demander une proposition
        System.out.println("Couleurs disponibles : R B V J O M");
        System.out.print("Entrez quatre couleurs : ");

        if (!scanner.hasNextLine()) {
            break;
        }

        String saisie = scanner.nextLine();

        // Envoyer la proposition à Partie
        if (!partie.proposer(saisie)) {
            System.out.println(
                "Saisie invalide ! Entrez quatre couleurs parmi R, B, V, J, O, M."
            );
        }
    }

    scanner.close();
}
        static void afficherLigne(int numero, Essai essai) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%5d   ", numero));
        for (int i = 0; i < 4; i++) {
            String code = essai == null ? "." : essai.getProposition().couleurA(i);
            sb.append(code).append(' ');
        }
        String bp = essai == null ? "-"
                : String.valueOf(essai.getResultat().getBienPlaces());
        String mp = essai == null ? "-"
                : String.valueOf(essai.getResultat().getMalPlaces());
        sb.append(String.format("  %2s %2s", bp, mp));
        System.out.println(sb);
    }
       
public static void afficherPlateau(Partie partie) {

    System.out.println("Essai   Proposition   BP MP");

    for (int i = 0; i < 10; i++) {

        if (i < partie.getNombreEssais()) {
            afficherLigne(i + 1, partie.getEssai(i));
        } else {
            afficherLigne(i + 1, null);
        }
    }
}
 
}
