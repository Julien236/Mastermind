/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.console;


/**
 *
 * @author julie
 */
public class Combinaison {
     public static final String COULEURS =
"RBVJOM";
    public static final int TAILLE = 4;
     
    public static boolean estValide(String texte) { 
        if (texte.length()!= TAILLE) {
            return false;
        }
        return true;
     
    
}}
