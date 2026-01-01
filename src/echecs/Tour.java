package echecs;

public class Tour extends Piece{

    public Tour(Couleur couleur) {
        super(Type.TOUR, couleur);
    }

    @Override
    public boolean estValideSpecifique(Position depart, Position arrivee) {
        int dx = arrivee.getLigne() - depart.getLigne();
        int dy = arrivee.getColonne() - depart.getColonne();

        return dx == 0 || dy == 0;
    }
}
