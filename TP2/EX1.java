package TP2;
public class EX1 {
    public static int[][] transpose(int[][] x){
            int [][] m= new int[3][3];
            for(int i=0;i<3;i++){
                for(int j=0;j<3;j++){
                    m[i][j]=x[j][i];
                }
            }
            return m;
        } 
  public static void main(String[] arg){
    int [][] matrice = {
        {1,2,3},{4,5,6},{7,8,9}
    };
    int [][] mt = transpose(matrice);
    // affichage
    for(int i=0;i<3;i++){
        for(int j=0;j<3;j++){
            System.out.print(mt[i][j]+" ");
            if(j==2) System.out.println(" ");
        }}}
    
     }

