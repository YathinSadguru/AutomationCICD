package Loops;

public class priramidEX {
    public static void main(String args[]){
        int i ;
        int j ;
        int k = 1;
        for(i=0; i<5 ; i++){
            for(j=1;j<5-i;j++){
                System.out.print(k);
                k++;
            }
            System.out.println();
        }

    }
}
