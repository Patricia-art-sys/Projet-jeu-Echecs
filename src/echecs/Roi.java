package echecs;

public class Roi extends Piece{


    public Roi(Couleur couleur) {
        super(Type.ROI, couleur);
    }

    @Override
    public boolean estValideSpecifique(Position depart, Position arrivee) {
        int dx = arrivee.getLigne() - depart.getLigne();
        int dy = arrivee.getColonne() - depart.getColonne();

        //déplacement du roi
        if(Math.abs(dx) <= 1  && Math.abs(dy) <= 1)
            return true;
        return false;
    }
}
