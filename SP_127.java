import java.util.ArrayList;

public class SP_127 {

    public static void lonely(ArrayList <Integer> nums){
        int n = nums.size()-1;

        for(int i=0;i<=n;i++){

            int current = nums.get(i);
            Boolean ans = true;

            for(int j=0;j<=n;j++){

                if(i==j){
                    continue;
                }else if((nums.get(i) == nums.get(j)) || 
                        (nums.get(j) == current-1) || 
                        (nums.get(j) == current+1)){
                    ans = false;
                    break;
                }

            }
            if(ans){
                System.out.println(current);
            }
        }
    }

    public static void main(String[] args) {
        ArrayList <Integer> List = new ArrayList<>();
        List.add(10);
        List.add(6);
        List.add(5);
        List.add(8);

        lonely(List);
    }
}


// if (i > 0 && nums.get(i - 1) == current) {
//     lonely = false;
// }

// if (i < nums.size() - 1 && nums.get(i + 1) == current) {
//     lonely = false;
// }

//use this when adjacent element should only appear in neighbor of the current element