package TP2;
public class EX2 {
     public static int trouve(int[] arg){
        int max=0;
        int x=1;
        for(int i=0;i<(arg.length -1);i++){
            if(arg[i] <arg[i+1]){
                x++;
            }else{
                if(max<x) max=x;
                x=1;
            }
        } return max;
     }
    public static void main(String[] arg){
       int[] arr={6,3,4,1,2,0,9};
       int max=trouve(arr);
        
       System.out.println(max);
    }
}
