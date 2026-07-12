public class SP_45 {

    public static int Trapping_Rainwater(int a[]){
        //Max bar level from left
        int left_max[] = new int[a.length];

        left_max[0] = a[0];
        for(int i=1;i<a.length;i++){
            left_max[i] = Math.max(left_max[i-1], a[i]);
        }

        //Max bar level from Right
        int right_max[] = new int[a.length];

        right_max[a.length-1] = a[a.length-1];
        for(int i=a.length-2;i>=0;i--){
            right_max[i] = Math.max(right_max[i+1], a[i]);
        }

        //Find Minimum Height Level of Water By Bar And Calculate Sum Of Trapping Water
        int sum=0;
        
        for(int i=0;i<a.length;i++){
            int water_level = Math.min(left_max[i], right_max[i]);

            sum += (water_level - a[i]);
        }
        return sum;
    }

    public static void main(String[] args) {
        int height[] = {4,2,0,6,3,2,5};
        
        int Ans = Trapping_Rainwater(height);

        System.out.println(Ans);
    }
}
