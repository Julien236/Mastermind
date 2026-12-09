/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.Random;

/**
 *
 * @author julie
 */
public class Combinaison {

    public static final String COULEURS
            = "RBVJOM";
    public static final int TAILLE = 4;

    private final String code;          // la combinaison mémorisée

    public Combinaison(String code) {   // le constructeur qui reçoit le code
        this.code = code;
    }

    public static String normaliser(String texte) {
        if (texte == null) {
            return "";
        }

        // supprime les espaces et met en majuscules
        String s = texte.replaceAll("\\s+", "").toUpperCase();

        // remplace les chiffres 1 à 6 par la couleur correspondante
        String resultat = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '1' && c <= '6') {
                resultat += COULEURS.charAt(c - '1');
            } else {
                resultat += c;
            }
        }
        return resultat;
    }

    public static boolean estValide(String texte) {
        texte = normaliser(texte);
        if (texte.length() != TAILLE) {
            return false;
        }
        for (int i = 0; i < texte.length(); i++) {
            char couleur = Character.toUpperCase(texte.charAt(i));
            if (COULEURS.indexOf(couleur) == -1) {
                return false;
            }
        }
        return true;
    }

    public static Combinaison tirer(Random random) {
        String code = "";
        for (int i = 0; i < TAILLE; i++) {
            int indice = random.nextInt(COULEURS.length());
            code += COULEURS.charAt(indice);
        }
        return new Combinaison(code);
    }
    public String getCode() {
    return code;
}
public String couleurA(int position) {
    return code.substring(position, position + 1);
}
}
