import java.util.Arrays;

public class SP_186 {

    public static int Min_ADP(int a[], int b[]){

        Arrays.sort(a);
        Arrays.sort(b);
        int min = 0;

        for(int i=0;i<a.length;i++){
            min += Math.abs(a[i]-b[i]);
        }
        return min;
    }

    public static void main(String[] args) {
        int a[] = {4,1,8,7};
        int b[] = {2,3,6,5};

        System.out.println(Min_ADP(a, b));
    }
}
