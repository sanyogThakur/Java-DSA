public class SP_82{

    public static boolean isSorted(int a[], int i){
        if(i == a.length - 1){
            return true;
        }
        if(a[i] > a[i+1]){
            return false;
        }

        return isSorted(a, i+1);
    }
    public static void main(String[] args) {
        int array[] = {1,2,3,4,5,6};
        System.out.println(isSorted(array, 0));
    }
}
