/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.console;
import java.util.Random;

/**
 *
 * @author julie
 */
public class Combinaison {
     public static final String COULEURS =
"RBVJOM";
    public static final int TAILLE = 4;
     
    public static boolean estValide(String texte) { 
        texte = normaliser(texte);
        if (texte.length()!= TAILLE) {
            return false;
        }
        for (int i = 0; i < texte.length(); i++) {
        char couleur = Character.toUpperCase(texte.charAt(i));
        if (COULEURS.indexOf(couleur) == -1){
            return false;
        }
    }
        return true;
    }
    public static String normaliser(String texte) {
        if (texte == null) {
            return "";
        }

        String resultat = texte.replaceAll("\\s+", "").toUpperCase();

        return resultat;
    }
public static Combinaison tirerSecret(Random random) {
    String code = "";
    for (int i = 0; i < 4; i++) {
        int indice = random.nextInt(COULEURS.length());
        code += COULEURS.charAt(indice);
    }
    return new Combinaison();
}     
    
}
