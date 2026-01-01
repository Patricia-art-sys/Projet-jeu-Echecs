package echecs;

public class Pion extends Piece{

    public Pion(Couleur couleur) {
        super(Type.PION, couleur);
    }

//    @Override
//    public boolean estValideSpecifique(Position depart, Position arrivee) {
//        int dx = arrivee.getLigne() - depart.getLigne();
//        int dy = arrivee.getColonne() - depart.getColonne();
//
//        if(getCouleur() == Couleur.NOIR){
//            if(depart.getLigne() == 1)
//                if((deltaLigne(depart,arrivee) == 2 || deltaColonne(depart,arrivee) == 1) && dy == 0) return true;
//            else return (dx == 1 && dy == 0);
//        }else{
//            if(depart.getLigne() == 6){
//                if((dx == -2 || dx == -1) && dy == 0){
//                    return true;
//                }
//            }else{
//                return (dx == -1 && dy == 0);
//            }
//        }return false;
//
//
//    }
    @Override
    public boolean estValideSpecifique(Position depart, Position arrivee) {
        int dx = arrivee.getLigne() - depart.getLigne();
        int dy = arrivee.getColonne() - depart.getColonne();

        // Le pion ne doit JAMAIS se déplacer en diagonale
        if (dy != 0) return false;

        if (getCouleur() == Couleur.BLANC) {
            // Ligne initiale
            if (depart.getLigne() == 6) {
                return dx == -1 || dx == -2;
            }
            // Autres positions : avance uniquement de 1
            return dx == -1;
        }

        // NOIR
        else {
            // Ligne initiale
            if (depart.getLigne() == 1) {
                return dx == 1 || dx == 2;
            }
            // Autres positions
            return dx == 1;
        }
    }
}

