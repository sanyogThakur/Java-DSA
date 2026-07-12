import java.util.ArrayList;

public class SP_126 {

    public static Boolean Monotonic(ArrayList <Integer> nums){
        int n = nums.size()-1;

        if(nums.get(0) < nums.get(1)){

            for(int i=0;i<=n-1;i++){
                if(nums.get(i) > nums.get(i+1)){
                    return false;
                }
            }

        }else{

            for(int i=0;i<=n-1;i++){
                if(nums.get(i) < nums.get(i+1)){
                    return false;
                }
            }

        }
        return true;
    }

    public static void main(String[] args) {
        ArrayList <Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(2);
        nums.add(3);

        System.out.println(Monotonic(nums));
    }
}
