//selection sort :- picking smallest Number then Swap, puting smallest number forward

public class Q51 {

    public static void arr(int x[]){
        for(int i=0;i<x.length;i++){
        System.out.print(x[i]);
        }
    }
    public static void main(String[] args) {
        
        int a[] = {7,8,3,2,1};

        for(int i=0;i<a.length-1;i++){

            int small = i;
            for(int j=i+1;j<a.length;j++){
                if(a[small] > a[j]){
                    small = j;
                }
            }
                int temp =a[i];
                a[i] = a[small];
                a[small] = temp;
        }

        arr(a);
    }
}
