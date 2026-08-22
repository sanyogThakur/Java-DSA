import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Queue;

public class SP_184{

    public static int ActivitySelection(int start[], int end[]){
        if(start.length == 0){
            System.out.println("There Are No Activity");
            return -1;
        }
        int arr[][] = new int[start.length][3];

        for(int i=0;i<arr.length;i++){
            arr[i][0] = i;
            arr[i][1] = start[i];
            arr[i][2] = end[i];
        }

        Arrays.sort(arr, Comparator.comparingInt(o -> o[2]));

        Queue<Integer> q = new LinkedList<>();
        q.add(arr[0][0]);
        int count = 1;
        int last = 0;

        for(int i=1;i<start.length;i++){
            if(arr[last][2] > arr[i][1]){
                continue;
            }
            q.add(arr[i][0]);
            last = i;
            count++;
        }

        while(!q.isEmpty()){
            System.out.println("A"+q.remove()+" ");
        }
        return count;
    }

    public static void main(String[] args) {
        int start[] = {10,1,5,3,8,0,12};
        int end[] = {11,4,7,6,9,2,14};

        System.out.println(ActivitySelection(start, end));
    }
}
