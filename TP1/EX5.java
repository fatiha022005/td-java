package TP1;
public class EX5 {
    public static void main(String[] arg){
        int a= Integer.parseInt(arg[0]);
        for(int i=2;i<=a;i++){
            while (a%i==0){
                System.out.print(i + " ");
                a/=i;
            }
        }
    }
}
