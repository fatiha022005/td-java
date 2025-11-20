package TP2;
public class exx1 {
    public static int[][] transpose(int[][] matrice){
      int [][] m = new int[3][3];
      for(int i=0;i<3;i++){
        for(int j=0;j<3;j++){
            m[i][j]=matrice[j][i];
        }
      }return m;
    }
    public static void main(String[] matrice){
       int [][] m = {
        {1,2,3},
        {4,5,6},
        {7,8,9}
       };
       int [][] n = transpose(m);
       // affichage
       for(int i=0;i<3;i++){
        for(int j=0;j<3;j++){
            System.out.print(n[i][j]+" ");
        }
        System.out.println(" ");
       }
    }
    
}
