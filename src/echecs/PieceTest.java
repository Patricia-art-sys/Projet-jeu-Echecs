package echecs;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Nested
class PieceTest {
    Reine reine;
    Roi roi;
    Cavalier cavalier;
    Tour tour;
    Fou fou;
    Pion pion;

    @BeforeEach
    void setUp() {
        this.reine = new Reine(Couleur.BLANC);
        this.roi = new Roi(Couleur.BLANC);
        this.cavalier = new Cavalier(Couleur.BLANC);
        this.tour = new Tour(Couleur.BLANC);
        this.fou = new Fou(Couleur.BLANC);
        this.pion = new Pion(Couleur.BLANC);
    }

    @Test
    void estValide() {
        assertTrue(this.reine.estValideSpecifique(new Position(7,3), new Position(4,3)));
        assertFalse(this.reine.estValideSpecifique(new Position(7,3), new Position(6,6)));

        assertTrue(this.roi.estValideSpecifique(new Position(7,4), new Position(6,5)));
        assertFalse(this.roi.estValideSpecifique(new Position(7,4), new Position(5,4)));

        assertTrue(this.cavalier.estValideSpecifique(new Position(7,6), new Position(5,5)));
        assertFalse(this.cavalier.estValideSpecifique(new Position(5, 2), new Position(5,0)));

        assertTrue(this.tour.estValideSpecifique(new Position(3,3), new Position(0,3)));
        assertFalse(this.tour.estValideSpecifique(new Position(3,3), new Position(7,7)));

        assertTrue(this.fou.estValideSpecifique(new Position(3,3), new Position(4,4)));
        assertFalse(this.fou.estValideSpecifique(new Position(6, 3), new Position(6,2)));

        assertTrue(this.pion.estValideSpecifique(new Position(6, 7), new Position(4,7)));
        assertFalse(this.pion.estValideSpecifique(new Position(5,1), new Position(3, 1)));
    }
}
