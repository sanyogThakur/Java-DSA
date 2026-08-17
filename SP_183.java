import java.util.LinkedList;
import java.util.Queue;

public class SP_183{

    public static int ActivitySelection(int start[], int end[]){
        if(start.length == 0){
            System.out.println("There Are No Activity");
            return -1;
        }
        int count = 1;
        Queue<Integer> arr = new LinkedList<>();
        arr.add(0);
        int last = 0;

        for(int i=1;i<start.length;i++){
            if(end[last] > start[i]){
                continue;
            }
            arr.add(i);
            last = i;
            count++;
        }

        while(!arr.isEmpty()){
            System.out.println("A"+arr.remove()+" ");
        }
        return count;
    }

    public static void main(String[] args) {
        int start[] = {1,3,0,5,8,5};
        int end[] = {2,4,6,7,9,9};

        System.out.println(ActivitySelection(start, end));
    }
}
