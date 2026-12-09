/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import mastermind.modele.Resultat;
import mastermind.modele.Evaluateur;
import mastermind.modele.Combinaison;
import java.util.Random;

/**
 *
 * @author julie
 */
public class Verification {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println(Combinaison.COULEURS.charAt(0));
        System.out.println(Combinaison.COULEURS.charAt(5));
        System.out.println(Combinaison.COULEURS.indexOf("B"));
        System.out.println(Combinaison.COULEURS.indexOf("M"));
        System.out.println(Combinaison.COULEURS.indexOf("X"));

        // TODO code application logic here
        System.out.println(Combinaison.estValide("r b r v"));
        System.out.println(Combinaison.estValide("RRRR"));
        System.out.println(Combinaison.estValide("RBR"));
        System.out.println(Combinaison.estValide("RBRVX"));
        System.out.println(Combinaison.estValide("R?RV"));
        System.out.println(Combinaison.estValide(""));

        System.out.println(Combinaison.normaliser("r b r v"));
        
        Random r1 = new Random(12);
        Random r2 = new Random(12);
        Combinaison t1 = Combinaison.tirer(r1);
        Combinaison t2 = Combinaison.tirer(r2);
        System.out.println(t1.getCode().equals(t2.getCode()) + " / "
                         + Combinaison.estValide(t1.getCode()));
        Combinaison secret = new Combinaison("RBRV");
        Combinaison proposition = new Combinaison("BRRR");

        Resultat resultat = Evaluateur.evaluer(secret, proposition);

        System.out.println("Bien placés : " + resultat.getBienPlaces());
        System.out.println("Mal placés : " + resultat.getMalPlaces());

}
        
        
      
    }
    

