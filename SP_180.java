import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;

public class SP_180{

    public static ArrayList<Integer> slidingWindow_M1(int a[], int k){
        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0;i<=a.length-k;i++){
            int max = a[i];
            for(int j=i+1;j<=i+k-1;j++){
                max = Math.max(max, a[j]);
            }
            list.add(max);
        }
        return list;
    }

    public static ArrayList<Integer> slidingWindow_M2(int a[], int k){
        ArrayList<Integer> list = new ArrayList<>();
        Deque<Integer> q = new LinkedList<>();

        for(int i=0;i<a.length;i++){
            int current = a[i];
            while(q.size() >= k || (!q.isEmpty() && q.peek() < current)){
                q.removeLast();
            }

            q.add(current);

            if(i+1 >= k){
                list.add(q.getFirst());
            }
        }

        return list;
    }

    public static void main(String[] args) {
        int arr[] = {1,3,-1,-3,5,3,2,1,6};

        ArrayList<Integer> list = slidingWindow_M2(arr, 3);

        int i=0;
        while(!list.isEmpty()){
            System.out.print(list.remove(i)+" ");
        }
    }
}
