import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Queue;

public class SP_163 {

    public static void maxSub(int arr[], int k){
        Queue<Integer> q = new ArrayDeque<>();
        ArrayList<Integer> list = new ArrayList<>();
        int fp = 0;
        int sp = k-1;
        while (sp < arr.length) {
            int maximum = 0;
            for(int i=fp;i<=sp;i++){
                maximum = Math.max(maximum, arr[i]);
            }
            list.add(maximum);
            fp++;
            sp++;
        }

        while (!list.isEmpty()) {
            System.out.print(list.remove(0)+" ");
        }
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,1,4,5,2,3,6};

        maxSub(arr, 3);
    }
}
