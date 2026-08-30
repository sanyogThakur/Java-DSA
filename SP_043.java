// public class SP_43 {

//     public static void Max_Subarray_by_Prefix(int a[], int start, int end){
//         int prefix_array[] = new int[5]; 
//         int sum=0;

//         for(int i=0;i<a.length;i++){
//             for(int j=i;j<=i;j++){
//                 sum += a[j];
//                 // prefix_array[i]=prefix_array[i-1] + a[i];
//             }
//             prefix_array[i]=sum;
//         }

//         System.out.println("Prefix Array Elements :");
//         for(int i=0;i<prefix_array.length;i++){
//             System.out.print(prefix_array[i]+" ");
//         }
//         System.out.println();

//         System.out.println(prefix_array[end]-prefix_array[start-1]);
//     }

//     public static void main(String[] args) {
//         int number[]={1,-2,6,-1,3};

//         Max_Subarray_by_Prefix(number,2,4);
//     }
// }


public class SP_43 {

    public static int Max_Subarray_by_Prefix(int a[]){

        int sum = 0;
        int Max_sum = Integer.MIN_VALUE; 
        int prefix_array[] = new int [a.length];

        // Build prefix array
        for(int i = 0; i < a.length; i++){
            prefix_array[i] = (i == 0) ? a[i] : prefix_array[i-1] + a[i];
        }

        // Print prefix array
        for(int i = 0; i < prefix_array.length; i++){
            System.out.print(prefix_array[i] + " ");
        }
        System.out.println();

        // Find maximum subarray sum
        for(int i = 0; i < prefix_array.length; i++){
            for(int j = i; j < prefix_array.length; j++){

                if(i == 0){
                    sum = prefix_array[j];
                } else {
                    sum = prefix_array[j] - prefix_array[i-1];
                }

                if(Max_sum < sum){
                    Max_sum = sum;
                }
            }
        }

        return Max_sum;
    }

    public static void main(String[] args) {
        int number[]={1,-2,6,-1,3};

        int Ans = Max_Subarray_by_Prefix(number);

        System.out.println(Ans);
    }
}
