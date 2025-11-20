package TP1;
public class EX4 {
    public static void main(String[] arg){
        int a= Integer.parseInt(arg[0]);
        int temp=0;
        for(int i=2 ;i<a/2;i++){
            if(i/2==0) temp++;
        }
        if(temp==0) System.out.println("true");
        else System.out.println("false");
    }
    
}
