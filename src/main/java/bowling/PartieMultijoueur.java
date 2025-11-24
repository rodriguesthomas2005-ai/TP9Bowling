package bowling;

import java.util.ArrayList;
import java.util.HashMap;

public class PartieMultijoueur implements IPartieMultiJoueurs {
    private boolean demaree = false;
    private HashMap<String, PartieMonoJoueur> joueursPartie;
    private String joueurActuel;
    private ArrayList<String> listeJoueurs;

    // Constructeurs
    public PartieMultijoueur(HashMap<String, PartieMonoJoueur> joueursPartie, ArrayList<String> listeJoueurs) {
        this.joueursPartie = joueursPartie;
        this.listeJoueurs = listeJoueurs;
    }

    public PartieMultijoueur() {
        this.joueursPartie = new HashMap<>();
        this.listeJoueurs = new ArrayList<>();
    }

    // Démarrage d'une nouvelle partie
    public String demarreNouvellePartie(String[] nomsDesJoueurs) {
        if (nomsDesJoueurs == null || nomsDesJoueurs.length == 0) {
            throw new IllegalStateException("Il faut au moins un joueur");
        }
        for (String j : nomsDesJoueurs) {
            joueursPartie.put(j, new PartieMonoJoueur());
            listeJoueurs.add(j);
        }
        joueurActuel = nomsDesJoueurs[0];
        demaree = true;
        return "Prochain tir : joueur " + joueurActuel + ", tour n° 1, boule n° 1";
    }

    // Enregistrement d'un lancer
    public String enregistreLancer(int nombreDeQuillesAbattues) {
        if (!demaree) {
            throw new IllegalStateException("La partie n'a pas démarré");
        }

        PartieMonoJoueur partieJoueur = joueursPartie.get(joueurActuel);

        if (partieJoueur.enregistreLancer(nombreDeQuillesAbattues)) {
            // Le joueur continue son tour
            return "Prochain tir : joueur " + joueurActuel
                    + ", tour n° " + partieJoueur.numeroTourCourant()
                    + ", boule n° " + partieJoueur.numeroProchainLancer();
        } else {
            // Vérifier si tous les joueurs ont terminé
            boolean tousTermines = true;
            for (String joueur : listeJoueurs) {
                if (!joueursPartie.get(joueur).estTerminee()) {
                    tousTermines = false;
                    break;
                }
            }
            if (tousTermines) {
                return "La partie est terminée";
            }

            // Passer au joueur suivant
            int index = listeJoueurs.indexOf(joueurActuel);
            if (index == listeJoueurs.size() - 1) {
                joueurActuel = listeJoueurs.get(0);
            } else {
                joueurActuel = listeJoueurs.get(index + 1);
            }

            PartieMonoJoueur prochain = joueursPartie.get(joueurActuel);
            return "Prochain tir : joueur " + joueurActuel
                    + ", tour n° " + prochain.numeroTourCourant()
                    + ", boule n° " + prochain.numeroProchainLancer();
        }
    }

    // Score pour un joueur donné
    public int scorePour(String nomDuJoueur) {
        if (!joueursPartie.containsKey(nomDuJoueur)) {
            throw new IllegalArgumentException("Joueur inconnu : " + nomDuJoueur);
        }
        return joueursPartie.get(nomDuJoueur).score();
    }
}
