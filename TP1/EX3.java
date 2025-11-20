package TP1;
public class EX3 {
    public static void main(String [] arg){
        int a= Integer.parseInt(arg[0]);
        int b = Integer.parseInt(arg[1]);
        int c=Integer.parseInt(arg[2]);
        int temp;
        if(a>b){
         temp=a;
         a=b;
         b=temp;
        }
        if(a>c){
         temp=a;
         a=c;
         c=temp;
        }
        if(b>c){
            temp=b;
            b=c;
            c=temp;
        }
        System.out.println("Les nombres dans l'ordre croissant sont : " + a + ", " + b + ", " + c);
    }
    
}
