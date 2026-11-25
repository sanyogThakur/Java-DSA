import java.util.ArrayList;
import java.util.List;

public class SP_206 {

    public static List<List<Integer>> Subset(int arr[]){
        List<List<Integer>> Outerlist = new ArrayList<>();

        //Adding Empty List First
        Outerlist.add(new ArrayList<>());

        //Creating And Adding Subsets
        for(int num : arr){
            //How Many New Subsets You Want To Make
            int n = Outerlist.size();
            for(int i=0;i<n;i++){
                List<Integer> Internallist = new ArrayList<>(Outerlist.get(i)); //Creating Second Half, Copying First Half (ith List) Then Making Changes in Copy List That Makes Second Half List

                //Adding Process
                Internallist.add(num);

                //Adding new List or Second Half List Or New List in Previous List To Get New List 
                Outerlist.add(Internallist);
            }
        }
        
        return Outerlist;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3};

        List<List<Integer>> Ans = Subset(arr);

        for(List<Integer> counter : Ans){
            System.out.println(counter);
        }
    }
}
