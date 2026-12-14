/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;
import java.util.ArrayList;
/**
 *
 * @author julie
 */
public class Partie {
    public static final int MAX_ESSAIS = 10;

    private final Combinaison secret;
    private final ArrayList<Essai> essais;
    private String etat;   // "en cours", "gagnee" ou "perdue"

    public Partie(Combinaison secret) {
        this.secret = secret;
        this.essais = new ArrayList<Essai>();   // liste vide au départ
        this.etat = "en cours";
    }

    // Renvoie true si la proposition a été enregistrée, false sinon
    public boolean proposer(String saisie) {

        // 1) Contrôles AVANT toute modification
        if (estTerminee()) {
            return false;
        }
        if (!Combinaison.estValide(saisie)) {
            return false;
        }

        // 2) Évaluation
        Combinaison proposition = new Combinaison(Combinaison.normaliser(saisie));
        Resultat resultat = Evaluateur.evaluer(secret, proposition);

        // 3) Enregistrement : exactement une ligne ajoutée
        essais.add(new Essai(proposition, resultat));

        // 4) Décision APRÈS l'enregistrement
        if (resultat.getBienPlaces() == 4) {
            etat = "gagnee";
        } else if (essais.size() == MAX_ESSAIS) {
            etat = "perdue";
        }
        // sinon l'état reste "en cours"

        return true;
    }

    public int getNombreEssais() {
        return essais.size();
    }

    public Essai getEssai(int i) {
        return essais.get(i);
    }

    public String getEtat() {
        return etat;
    }

    public boolean estTerminee() {
        return etat.equals("gagnee") || etat.equals("perdue");
    }

    // Secret caché pendant la partie, révélé à la fin
    public String getSecretRevele() {
        if (estTerminee()) {
            return secret.getCode();
        }
        return "????";
    }
    
}
