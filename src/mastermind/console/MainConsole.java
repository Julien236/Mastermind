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
/**
 *
 * @author julie
 */
public class MainConsole {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
               Combinaison secret = new Combinaison("RBRV");
        String[] codes = {"JJOO", "RRRR", "BRRR"};

        ArrayList<Essai> historique = new ArrayList<>();
        for (String code : codes) {
            Combinaison proposition = new Combinaison(code);
            Resultat resultat = Evaluateur.evaluer(secret, proposition);
            historique.add(new Essai(proposition, resultat));
        }

        Essai deuxieme = historique.get(1);
        System.out.println(deuxieme.getProposition().getCode() + " / "
                + deuxieme.getResultat().getBienPlaces() + " / "
                + deuxieme.getResultat().getMalPlaces());
        System.out.println();

        System.out.println("Essai   Proposition   BP MP");
        for (int i = 0; i < 10; i++) {
            afficherLigne(i + 1, i < historique.size() ? historique.get(i) : null);
        }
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
}
