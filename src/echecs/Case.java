package echecs;

public class Case{
    private Piece piece;

    public Case(){
        piece = null;
    }
    public Case(Piece piece){
        this.piece = piece;
    }

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    public boolean caseOccupee(){
        return piece != null;
    }

    public boolean caseOccupeeParCouleur(Couleur couleur){
        return (caseOccupee() && piece.getCouleur() == couleur);
    }
    public Piece retirerPiece(){
        if(caseOccupee()) {
            Piece p = this.piece;
            this.piece = null;
            return p;
        }
        return null;
    }

}
