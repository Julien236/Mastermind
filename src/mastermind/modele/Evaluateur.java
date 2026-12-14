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

        // Premier passage : chercher les bien placés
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
System.out.println("BP = " + bienPlaces);
System.out.println("Secret restant : "
        + java.util.Arrays.toString(resteSecret));
System.out.println("Proposition restante : "
        + java.util.Arrays.toString(resteProposition));
        // Deuxième passage : chercher les mal placés
        for (int i = 0; i < 6; i++) {
            malPlaces += Math.min(resteSecret[i], resteProposition[i]);
        }

        return new Resultat(bienPlaces, malPlaces);
}
}