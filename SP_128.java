import java.util.ArrayList;

public class SP_128 {
    public static int Frequent(ArrayList <Integer> nums, int key){

        int n = nums.size()-1;
        int max = 0;

        for(int i=0;i<=n;i++){
            max = Math.max(max, nums.get(i));
        }

        
        int fre[] = new int[max];

        for(int i=0;i<=n;i++){
            if(nums.get(i) == key){
                fre[nums.get(i+1)]++;
            }
        }

        int idx = -1;
        max = 0;
        for(int i=0;i<=fre.length-1;i++){
            if(max < fre[i]){
                max = fre[i];
                idx = i;
            }
        }

        return idx;
    }
    public static void main(String[] args) {

        ArrayList <Integer> list = new ArrayList<>();
        list.add(1);
        list.add(100);
        list.add(200);
        list.add(1);
        list.add(100);

        System.out.print(Frequent(list, 1));
    }
}
