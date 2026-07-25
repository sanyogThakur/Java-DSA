import java.util.*;

public class SP_161 {

    public static void sort(Queue<Integer> q){
        List<Integer> list = new ArrayList<>(q);

        Collections.sort(list);

        while (!q.isEmpty()) {
            q.remove();
        }

        for(int i=0; i<list.size(); i++){
            q.add(list.get(i));
        }
    }

    public static int nRopes(int arr[]){
        int minCost = 0;
        Queue<Integer> q = new LinkedList<>();

        //for pushing element in queue 
        for(int i=0;i<arr.length;i++){
            q.add(arr[i]);
        }

        while (q.size() > 1) {
            sort(q);
            int first = q.remove();
            int second = q.remove();
            int combine_cost = first + second;

            minCost += combine_cost;

            q.add(combine_cost);
        }
        return minCost; 
    }

    public static void main(String[] args) {
        int arr[] = {4,3,2,6};

        System.out.println(nRopes(arr));
    }
}
