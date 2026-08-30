public class SP_44 {

    public static int subarray_sum_by_kadans(int a[]){
        int sum = 0;
        int max_sum=Integer.MIN_VALUE;

        for(int i=0;i<a.length;i++){
            sum += a[i];

            if(sum < 0){
                sum = 0;
            }

            max_sum = Math.max(sum, max_sum);
        }

        return max_sum;

    }

    // public static int special_case_kadanas(int b[]){
    //     int small = Integer.MAX_VALUE;

    //     for(int i=0;i<b.length;i++){
    //         if(b[i] < small){
    //             small = b[i]; 
    //         }
    //     }

    //     return small;
    // }

    public static void main(String[] args) {
        int number[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        // int special_case[] = {-2,-6,-4,-7,-9};
        
        int ans=subarray_sum_by_kadans(number);
        // int Ans = special_case_kadanas(special_case);

        System.out.println(ans);
        // System.out.println(Ans);
    }
}
