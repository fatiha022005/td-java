package TP1;

public class EX7 {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);

        int max = (a > b) ? a : b; 
            while(true){
                if (max % a == 0 && max % b == 0) {
                System.out.println("Le PPCM de " + a + " et " + b + " est : " + max);
                break;
            }
            max++; 
            } 
        }
    }

