package TP2;
public class EX3 {
   public static int grande(int[] arg){
   int max=0;
   int c=1;
   for(int i=0; i<(arg.length -1);i++){
    if(arg[i]<=arg[i+1]){
        c++;
    }else{
        if(max<c){
            max=c;
            c=1;
        }
    }
   }return max;
   }
   public static void main(String[] arg){
   int arr[]={7,8,4,1,2,3,4,6};
   int c=grande(arr);
   System.out.println("la plus grande sequence est"+c);
   } 
}
