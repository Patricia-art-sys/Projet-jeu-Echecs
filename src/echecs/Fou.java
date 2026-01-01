package echecs;

public class Fou extends Piece{

    public Fou(Couleur couleur) {
        super(Type.FOU, couleur);
    }

    @Override
    public boolean estValideSpecifique(Position depart, Position arrivee) {
        int dx = arrivee.getLigne() - depart.getLigne();
        int dy = arrivee.getColonne() - depart.getColonne();

        return Math.abs(dx) == Math.abs(dy);
    }
}
