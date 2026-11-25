import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SP_207 {
    //Using End Variable in this End = n remembers First half End, (Start = End (Use For Only Duplication Occurs))Start is Only Use to select 2nd Half So It Can  Start Creating New List From There
    /*
    public static List<List<Integer>> Subset_withDupli(int arr[]) {

        int start = 0;
        int end = 0;

        // Sorting Process
        Arrays.sort(arr);

        // Creating Outer List
        List<List<Integer>> Outerlist = new ArrayList<>();

        // Adding Empty List First
        Outerlist.add(new ArrayList<>());

        // Creating And Adding Subsets
        for (int i = 0; i < arr.length; i++) {

            // If current element is duplicate
            if (i > 0 && arr[i] == arr[i - 1]) {
                start = end;
            } else {
                start = 0;
            }

            // Store current size before creating new subsets
            int n = Outerlist.size();

            for (int j = start; j < n; j++) {

                List<Integer> Internallist =
                        new ArrayList<>(Outerlist.get(j));

                // Adding Process
                Internallist.add(arr[i]);

                // Adding new List
                Outerlist.add(Internallist);
            }

            // New subsets created in this iteration end here
            end = n;
        }

        return Outerlist;
    }
    */

    public static List<List<Integer>> Subset_withDupli(int arr[]){
        int start = 0;
        
        //Sorting Process
        Arrays.sort(arr);

        //Creting Outer List
        List<List<Integer>> Outerlist = new ArrayList<>();

        //Adding Empty List First
        Outerlist.add(new ArrayList<>());

        //Creating And Adding Subsets
        for(int i=0;i<arr.length;i++){
            if(i > 0 && arr[i] == arr[i-1]){
                start = ((int)Outerlist.size() / 2);
            }
            //How Many New Subsets You Want To Make
            int n = Outerlist.size();

            for(int j=start;j<n;j++){
                List<Integer> Internallist = new ArrayList<>(Outerlist.get(j)); //Creating Second Half, Copying First Half (ith List) Then Making Changes in Copy List That Makes Second Half List

                //Adding Process
                Internallist.add(arr[i]);

                //Adding new List or Second Half List Or New List in Previous List To Get New List 
                Outerlist.add(Internallist);
            }
            start = 0;
        }
        
        return Outerlist;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,2};

        List<List<Integer>> Ans = Subset_withDupli(arr);

        for(List<Integer> counter : Ans){
            System.out.println(counter);
        }
    }
}
