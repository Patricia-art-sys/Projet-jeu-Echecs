public class Main {
    public static void main(String[] args) {
        int[][] tab;
        tab = new int[][]{
                {1, 2, 3},
                {0, 0, 0},
                {2, 3, 4}
        };
        String mot = "";
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                System.out.printf(String.valueOf(tab[i][j]));
            }
            System.out.println();
        }

//        Echiquier e = new Echiquier();
//        e.debuter();
//
//        for(int i = 0; i < e.getLocation().length; i++){
//            for(int j = 0; j < e.getLocation().length; j++){
//                System.out.printf(String.valueOf(e.getLocation()[i][j].getPiece()));
//            }
//            System.out.println();
//        }
    }
}