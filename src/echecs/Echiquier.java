package echecs;

public class Echiquier implements MethodesEchiquier{
    private Case[][] location;

    public Echiquier() {
        location = new Case[8][8];

        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                location[i][j] = new Case();
            }
        }
    }

    public Case[][] getLocation() {
        return location;
    }

    @Override
    public void debuter() {

        for(int i = 0; i <= 1; i++){
            for(int j = 0; j <= 7; j++){
                if(i == 0 && (j == 0 || j == 7))
                    location[i][j].setPiece(new Tour(Couleur.NOIR));
                else if(i == 0 && (j == 1 || j == 6))
                    location[i][j].setPiece(new Cavalier(Couleur.NOIR));
                else if(i == 0 && (j == 2 || j == 5))
                    location[i][j].setPiece(new Fou(Couleur.NOIR));
                else if(i == 0 && j == 3)
                    location[i][j].setPiece(new Roi(Couleur.NOIR));
                else if(i == 0 && j == 4)
                    location[i][j].setPiece(new Reine(Couleur.NOIR));
                else if(i == 1)
                    location[i][j].setPiece(new Pion(Couleur.NOIR));
            }
        }
        for(int i = 2; i<=5; i++){
            for(int j = 0; j < 8; j++){
                location[i][j].setPiece(null);
            }
        }
        for(int i = 6; i <= 7; i++){
            for(int j = 0; j <= 7; j++){
                if(i == 7 && (j == 0 || j == 7))
                    location[i][j].setPiece(new Tour(Couleur.BLANC));
                else if(i == 7 && (j == 1 || j == 6))
                    location[i][j].setPiece(new Cavalier(Couleur.BLANC));
                else if(i == 7 && (j == 2 || j == 5))
                    location[i][j].setPiece(new Fou(Couleur.BLANC));
                else if(i == 7 && j == 3)
                    location[i][j].setPiece(new Roi(Couleur.BLANC));
                else if(i == 7 && j == 4)
                    location[i][j].setPiece(new Reine(Couleur.BLANC));
                else if(i == 6)
                    location[i][j].setPiece(new Pion(Couleur.BLANC));
            }
        }
    }

    @Override
    public Case getCase(int ligne, int colonne) {
        return location[ligne][colonne];
    }

    @Override
    public boolean cheminPossible(Position depart, Position arrivee) {

        int dLn = depart.getLigne();
        int dCol = depart.getColonne();
        int aLn = arrivee.getLigne();
        int aCol = arrivee.getColonne();

        int deltaX = aCol - dCol;
        int deltaY = aLn - dLn;

        boolean arriveeEstOccupee = location[aLn][aCol].caseOccupee();

        Piece piece = location[dLn][dCol].getPiece();
        Couleur couleurD = arriveeEstOccupee ? location[dLn][dCol].getPiece().getCouleur() : null;
        Couleur couleurA = arriveeEstOccupee ? location[aLn][aCol].getPiece().getCouleur() : null;
        if(dLn == aLn && dCol == aCol)
            return true;

        if (piece == null)
            return false;
        if (!piece.estValide(depart, arrivee))
            return false;
        if (dLn == aLn && dCol == aCol) {
            return true;
        }
        if (arriveeEstOccupee)
            if (couleurD == couleurA)
                return false;

        //gestion des pions
        if (piece.getType() == Piece.Type.PION) {
            int direction = (piece.getCouleur() == Couleur.BLANC) ? -1 : 1;
            // Déplacement en ligne droite
            if (dCol == aCol) { // même colonne
                // 1 case en avant
                if (aLn == dLn + direction) {
                    if (!arriveeEstOccupee) return true;
                    return false;
                }
                // 2 cases en avant (seulement si sur ligne initiale)
                if (aLn == dLn + 2 * direction) {
                    boolean surLigneInitiale =
                            (piece.getCouleur() == Couleur.BLANC && dLn == 6) || (piece.getCouleur() == Couleur.NOIR && dLn == 1);
                    if (surLigneInitiale) {

                        // case intermédiaire
                        int caseInterLigne = dLn + direction;
                        if (!location[caseInterLigne][dCol].caseOccupee() && !arriveeEstOccupee)
                            return true;
                    }
                    return false;
                }
            }
            if (aLn == dLn + direction && Math.abs(aCol - dCol) == 1) {
                if (arriveeEstOccupee)
                    return true;
                return false;
            }
        }

        int signeLigne = aLn > dLn ? 1 : -1;
        int signeCol = aCol > dCol ? 1 : -1;

        if(piece.getType() == Piece.Type.TOUR){
            if(piece.estValide(depart, arrivee)){
                //déplacement vertical sur la même colonne
                if(dCol == aCol){
                    for(int i = dLn + signeLigne; i != aLn; i += signeLigne)
                        if(location[i][dCol].caseOccupee())
                            return false;
                //déplacement horizontal sur la même ligne
                }else{
                    for(int i = dCol + signeCol; i != aCol; i += signeCol){
                        if(location[dLn][i].caseOccupee())
                            return false;
                    }
                }

            }
        }
        int diagonaleLin = deltaY > 0 ? 1 : -1;
        int diagonaleCol = deltaX > 0 ? 1 : -1;

        if(piece.getType() == Piece.Type.FOU){
            if(piece.estValide(depart,arrivee)){
                //déplacement en diagonale
                int debutLn = dLn + diagonaleLin;
                int debutCol = dCol+ diagonaleCol;
                while(debutLn != aLn && debutCol != aCol){
                    if(location[debutLn][debutCol].caseOccupee())
                        return false;
                    debutLn += diagonaleLin;
                    debutCol += diagonaleCol;
                }

            }
        }

        if(piece.getType() == Piece.Type.REINE){
            if(piece.estValide(depart,arrivee)){
                //déplacement vertical sur la même colonne
                if(dCol == aCol){
                    for(int i = dLn + signeLigne; i != aLn; i += signeLigne)
                        if(location[i][dCol].caseOccupee())
                            return false;
                    //déplacement horizontal sur la même ligne
                }
                else if(dLn == aLn){
                    for(int i = dCol + signeCol; i != aCol; i += signeCol){
                        if(location[dLn][i].caseOccupee())
                            return false;
                    }
                }
                //déplacement en diagonale
                else if(Math.abs(deltaX) == Math.abs(deltaY)){
                    int debutLn = dLn + diagonaleLin;
                    int debutCol = dCol+ diagonaleCol;
                    while(debutLn != aLn && debutCol != aCol){
                        if(location[debutLn][debutCol].caseOccupee())
                            return false;
                        debutLn += diagonaleLin;
                        debutCol += diagonaleCol;
                    }
                }
            }
        }

        if(piece.getType() == Piece.Type.ROI){
            if(piece.estValide(depart,arrivee)){
                //déplacement vertical sur la même colonne
                if(dCol == aCol){
                    for(int i = dLn + signeLigne; i != aLn; i += signeLigne)
                        if(location[i][dCol].caseOccupee())
                            return false;
                    //déplacement horizontal sur la même ligne
                }
                else if(dLn == aLn){
                    for(int i = dCol + signeCol; i != aCol; i += signeCol){
                        if(location[dLn][i].caseOccupee())
                            return false;
                    }
                }
                else if(Math.abs(deltaX) <= 1 && Math.abs(deltaY) <= 1){
                    int debutLn = dLn + diagonaleLin;
                    int debutCol = dCol+ diagonaleCol;
                    while(debutLn != aLn && debutCol != aCol){
                        if(location[debutLn][debutCol].caseOccupee())
                            return false;
                        debutLn += diagonaleLin;
                        debutCol += diagonaleCol;
                    }
                }
            }
        }

        if(piece.getType() == Piece.Type.CAVALIER){
            if(piece.estValide(depart,arrivee)){
                return true;
            }
        }
        return true;
    }


    @Override
    public boolean captureParUnPionPossible(Position depart, Position arrivee) {
        int dLn = depart.getLigne();
        int dCol = depart.getColonne();
        int aLn = arrivee.getLigne();
        int aCol = arrivee.getColonne();

        boolean arriveeEstOccupee = location[aLn][aCol].caseOccupee();

        Piece piece = location[dLn][dCol].getPiece();

        if(piece.getType() == Piece.Type.PION){
            int direction = (piece.getCouleur() == Couleur.BLANC) ? -1 : 1;
            if(arriveeEstOccupee){
                if(piece.getCouleur() != location[aLn][aCol].getPiece().getCouleur()){
                    if (aLn == dLn + direction && Math.abs(aCol - dCol) == 1){
                        Piece pieceCapturee = location[aLn][aCol].getPiece();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public String toString(){
        String board = "";
        for(int ligne = 0; ligne < 8; ligne++){
            for(int col = 0; col < 8; col++){
                if(getCase(ligne, col).caseOccupee()){
                    board += "[" + getCase(ligne, col).getPiece().toString() + "] " ;
                }else{
                    board += "[    ] ";
                }
            }
            board += "\n";
        }
        return board;
    }
}
