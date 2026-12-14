/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import mastermind.modele.Resultat;
import mastermind.modele.Evaluateur;
import mastermind.modele.Combinaison;
import java.util.Random;
import mastermind.modele.Essai;
import mastermind.modele.Partie;

public class Verification {

    // Test : protéger le compteur et le secret
    private static void testProtegerCompteur() {
        System.out.println("--- Proteger le compteur et le secret ---");
        Partie p = new Partie(new Combinaison("RBRV"));
        System.out.println("Secret public : " + p.getSecretRevele());

        boolean a = p.proposer("XYZ");
        System.out.println(a + " / " + p.getNombreEssais());

        boolean b = p.proposer("b r r r");
        System.out.println(b + " / " + p.getNombreEssais());

        Essai e = p.getEssai(0);
        System.out.println(e.getProposition().getCode() + " / "
                + e.getResultat().getBienPlaces() + " / "
                + e.getResultat().getMalPlaces());
    }

    // Test : gagner au dixième essai
    private static void testGagnerAuDixieme() {
        System.out.println("--- Gagner au dixieme essai ---");
        Partie p = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 9; i++) {
            p.proposer("JJOO");
        }
        p.proposer("RBRV");
        System.out.println(p.getEtat() + " / " + p.getNombreEssais()
                + " / " + p.getSecretRevele());

        boolean encore = p.proposer("JJOO");
        System.out.println(encore + " / " + p.getNombreEssais());

        Essai dernier = p.getEssai(9);
        System.out.println(dernier.getResultat().getBienPlaces() + " BP, "
                + dernier.getResultat().getMalPlaces() + " MP");
    }

    // Test : épuiser les essais
    private static void testEpuiserEssais() {
        System.out.println("--- epuiser les essais ---");
        Partie p = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 10; i++) {
            p.proposer("JJOO");
        }
        System.out.println(p.getEtat() + " / " + p.getNombreEssais()
                + " / " + p.getSecretRevele());

        Essai premier = p.getEssai(0);
        Essai dernier = p.getEssai(9);
        System.out.println(premier.getProposition().getCode() + " ("
                + premier.getResultat().getBienPlaces() + ","
                + premier.getResultat().getMalPlaces() + ")");
        System.out.println(dernier.getProposition().getCode() + " ("
                + dernier.getResultat().getBienPlaces() + ","
                + dernier.getResultat().getMalPlaces() + ")");
    }   // <- la méthode se termine ICI, sans aucun appel à l'intérieur

    public static void main(String[] args) {

        // ===== JALON 1 =====
        System.out.println("--- Jalon 1 ---");
        System.out.println(Combinaison.COULEURS.charAt(0));
        System.out.println(Combinaison.COULEURS.charAt(5));
        System.out.println(Combinaison.COULEURS.indexOf("B"));
        System.out.println(Combinaison.COULEURS.indexOf("M"));
        System.out.println(Combinaison.COULEURS.indexOf("X"));

        System.out.println(Combinaison.estValide("r b r v"));
        System.out.println(Combinaison.estValide("RRRR"));
        System.out.println(Combinaison.estValide("RBR"));
        System.out.println(Combinaison.estValide("RBRVX"));
        System.out.println(Combinaison.estValide("R?RV"));
        System.out.println(Combinaison.estValide(""));

        // Lire les positions (attendu : R B R V)
        Combinaison lue = new Combinaison(Combinaison.normaliser("r b r v"));
        System.out.println(lue.couleurA(0) + " " + lue.couleurA(1) + " "
                + lue.couleurA(2) + " " + lue.couleurA(3));

        Random r1 = new Random(12);
        Random r2 = new Random(12);
        Combinaison t1 = Combinaison.tirer(r1);
        Combinaison t2 = Combinaison.tirer(r2);
        System.out.println(t1.getCode().equals(t2.getCode()) + " / "
                + Combinaison.estValide(t1.getCode()));

        // ===== JALON 2 =====
        System.out.println("--- Jalon 2 : tableau de regression ---");
        tester("RBRV", "RBRV");   // 4 0
        tester("RBRV", "JJOO");   // 0 0
        tester("RBRV", "RRRR");   // 2 0
        tester("RBRV", "BRRR");   // 1 2
        tester("RBRV", "BRVR");   // 0 4
        tester("RBVJ", "BBOO");   // 1 0
        tester("RRBB", "BBRR");   // 0 4
        tester("RRRR", "RBBB");   // 1 0
        tester("RBVJ", "RBVM");   // 3 0

        System.out.println("--- Un seul bleu disponible ---");
        tester("RBVJ", "BBOO");   // 1 0
        tester("RBVJ", "OBOO");   // 1 0

        System.out.println("--- Enchaîner les appels ---");
        tester("RBRV", "BRRR");   // 1 2
        tester("RBRV", "JJOO");   // 0 0
        tester("RBRV", "BRRR");   // 1 2

        // Il est impossible d'obtenir 3 BP et 1 MP.
        // Après 3 BP, il ne reste qu'une position.
        // Si les couleurs sont identiques : 4 BP.
        // Si elles sont différentes : 3 BP et 0 MP.
        tester("RBRV", "RBRJ");   // 3 0

        // ===== JALON 4 =====
        testProtegerCompteur();
        testGagnerAuDixieme();
        testEpuiserEssais();
    }

    public static void tester(String secretCode, String propositionCode) {
        Combinaison secret = new Combinaison(secretCode);
        Combinaison proposition = new Combinaison(propositionCode);

        Resultat resultat = Evaluateur.evaluer(secret, proposition);

        System.out.println("Secret : " + secretCode
                + " | Proposition : " + propositionCode);
        System.out.println("BP : " + resultat.getBienPlaces()
                + " | MP : " + resultat.getMalPlaces());
        System.out.println("-----------------------------");
    }
}
