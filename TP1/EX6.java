package TP1;
public class EX6 {
    public static int pgcd(int a, int b){
        if(b==0) return a;
        else 
        return pgcd(b, a%b);
    }
 
public static void main(String[] arg){
    int a= Integer.parseInt(arg[0]);
    int b = Integer.parseInt(arg[1]);
    int reslt=pgcd(a,b);
    System.out.println("pgcd de "+a+" et "+b+" est : "+reslt);
}
}
