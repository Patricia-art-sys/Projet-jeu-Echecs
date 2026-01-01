package echecs;

public class Reine extends Piece{


    public Reine(Couleur couleur) {
        super(Type.REINE, couleur);
    }

    @Override
    public boolean estValideSpecifique(Position depart, Position arrivee) {
        int dx = arrivee.getLigne() - depart.getLigne();
        int dy = arrivee.getColonne() - depart.getColonne();

        return (dx == 0 || dy == 0) || (Math.abs(dx) == Math.abs(dy));
    }
}
