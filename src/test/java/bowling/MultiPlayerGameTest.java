package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MultiPlayerGameTest {

    private PartieMultijoueur partie;

    @BeforeEach
    void setUp() {
        partie = new PartieMultijoueur();
    }

    @Test
    void testDemarrageSansJoueurs() {
        assertThrows(IllegalStateException.class, () -> partie.demarreNouvellePartie(null));
    }

    @Test
    void testDemarrageAvecDeuxJoueurs() {
        String[] joueurs = {"Alice", "Bob"};
        String message = partie.demarreNouvellePartie(joueurs);
        assertTrue(message.contains("joueur Alice"));
        assertTrue(message.contains("tour n° 1"));
    }

    @Test
    void testAlternanceDesJoueurs() {
        String[] joueurs = {"Alice", "Bob"};
        partie.demarreNouvellePartie(joueurs);

        // Alice joue
        String msg1 = partie.enregistreLancer(5);
        assertTrue(msg1.contains("joueur Alice"));

        String msg2 = partie.enregistreLancer(4);
        assertTrue(msg2.contains("joueur Bob"));
        // Bob prend la main
        String msg3 = partie.enregistreLancer(4);
        assertTrue(msg3.contains("joueur Bob"));

        String msg4 = partie.enregistreLancer(4);
        assertTrue(msg4.contains("joueur Alice"));
        // Retour à Alice
        String msg5 = partie.enregistreLancer(3);
        assertTrue(msg5.contains("joueur Alice"));
    }

    @Test
    void testScorePourChaqueJoueur() {
        String[] joueurs = {"Alice", "Bob"};
        partie.demarreNouvellePartie(joueurs);

        // Alice fait tomber 5 quilles
        partie.enregistreLancer(5);
        assertEquals(5, partie.scorePour("Alice"));

        // Bob fait tomber 2 quilles
        partie.enregistreLancer(2);
        assertEquals(7, partie.scorePour("Alice"));
    }

    @Test
    void testFinDePartie() {
        String[] joueurs = {"Alice"};
        partie.demarreNouvellePartie(joueurs);

        // Simuler une partie complète (20 lancers à 0)
        for (int i = 0; i < 19; i++) {
            partie.enregistreLancer(0);
        }

        String msg = partie.enregistreLancer(0);
        assertEquals("La partie est terminée", msg);
    }
}
