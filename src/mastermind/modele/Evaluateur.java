/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

/**
 *
 * @author julie
 */
public class Evaluateur {
      public static Resultat evaluer(Combinaison secret, Combinaison proposition) {

        int bienPlaces = 0;
        int malPlaces = 0;

        int[] resteSecret = new int[6];
        int[] resteProposition = new int[6];

        for (int i = 0; i < 4; i++) {

            String s = secret.couleurA(i);
            String p = proposition.couleurA(i);

            if (s.equals(p)) {
                bienPlaces++;
            } else {
                int indiceS = Combinaison.COULEURS.indexOf(s);
                int indiceP = Combinaison.COULEURS.indexOf(p);

                resteSecret[indiceS]++;
                resteProposition[indiceP]++;
            }
        }
         for (int c = 0; c < 6; c++) {
            int nbSecret = resteSecret[c];
            int nbProposition = resteProposition[c];

            // on ajoute le plus petit des deux nombres
            if (nbSecret < nbProposition) {
                malPlaces = malPlaces + nbSecret;
            } else {
                malPlaces = malPlaces + nbProposition;
            }
        }

        return new Resultat(bienPlaces, malPlaces);
    }
}
