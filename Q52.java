//insertion sort :- in this we have two part's sorted and un-sorted we shift(copy) elements and move to sorted part.

public class Q52 {

    public static void arryy(int x[]){
        for(int i=0;i<x.length;i++){
            System.out.print(x[i]);
        }
    }
    public static void main(String[] args) {
        
        int arry[] = {7,8,3,2,1};

        int n = arry.length;

        for(int i=1;i < n;i++){

            // Forward 
            int key = arry[i];

            //backward
            int sorted_start = i-1;

            while (sorted_start >= 0 && arry[sorted_start] > key) {
                arry[sorted_start+1 /*Key*/] = arry[sorted_start] ;
                sorted_start--;
            }

            arry[sorted_start+1] = key;
        }
        arryy(arry);
    }
}
