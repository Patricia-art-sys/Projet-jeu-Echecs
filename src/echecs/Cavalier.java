package echecs;

public class Cavalier extends Piece{

    public Cavalier(Couleur couleur) {
        super(Type.CAVALIER, couleur);
    }

    @Override
    public boolean estValideSpecifique(Position depart, Position arrivee) {
        int dx = arrivee.getLigne() - depart.getLigne();
        int dy = arrivee.getColonne() - depart.getColonne();

        return (Math.abs(deltaLigne(depart,arrivee)) == 2 && Math.abs(deltaColonne(depart,arrivee)) == 1) || (Math.abs(deltaColonne(depart,arrivee)) == 1 && Math.abs(dy) == 2);

    }
}
