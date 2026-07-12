public class SP_91 {
    public static void occurrences(int n, int a[], int key){
        if(n == a.length){
            return;
        }

        if(a[n] == key){
            System.out.print(n+" ");
        }
        
        occurrences(n+1, a, key);
    }
    public static void main(String[] args) {
        int array[] = {3,2,4,5,6,2,7,2,2};
        occurrences(0, array, 2);
    }
}
