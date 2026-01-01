package echecs;

public class Position {
    private int ligne ; // de 0 à 7 voir schéma
    private int colonne; // de 0 à 7

    public Position(int ligne, int colonne) {
        this.ligne = ligne;
        this.colonne= colonne;
    }

    public int getLigne ()
    {
        return ligne;
    }

    public int getColonne ()
    {
        return colonne;
    }

    public void setLigne (int ligne)
    {
        this.ligne = ligne;
    }

    public void setColonne (int colonne)
    {
        this.colonne = colonne;
    }

    @Override
    public boolean equals(Object o){
        if(!(o instanceof Position))
            return false;

        if(o == this)
            return true;

        Position p = (Position)o;
        if(ligne == p.ligne && colonne == p.colonne)
            return true;

        return false;
    }
}
