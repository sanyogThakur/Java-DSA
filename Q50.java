//Bubble sort :- Comparing value one by one then pushing biggest element in last

public class Q50 {

    public static void arry(int x[]){
        for(int i=0;i<x.length;i++){
            System.out.print(x[i]);
        }
    }
    public static void main(String[] args) {
        int a[] = {7,8,3,1,2};

        for(int i=0;i<a.length-1;i++){
            for(int j=0;j<a.length-i-1;j++){
                //swap
                if(a[j] > a[j+1]){
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }
        arry(a);
    }
}
 