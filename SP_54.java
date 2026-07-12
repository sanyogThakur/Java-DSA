public class SP_54 {

    public static void counting_sort(int a[]){
        int max_number = 0;

        for(int i=0;i<a.length;i++){
            max_number = Math.max(max_number,a[i]);
        }

        int count_array[] = new int[max_number+1];

        for(int i=0;i<a.length;i++){
            for(int j=0;j<count_array.length;j++){
                if(a[i] == j){
                    count_array[j] +=1;
                }
                // Or This Inner loop Can Be Discard
                // count_array[a[i]]++;
            }
        }

        int k = 0; 
        for(int i=0;i<count_array.length;i++){
            for(int j=0;j<count_array[i];j++){
                a[k] = i;
                k++;
            }
        }
    }

    public static void main(String[] args) {
        int number[] = {1,4,1,3,2,4,3,7};

        counting_sort(number);

        for(int i=0;i<number.length;i++){
            System.out.print(number[i]+" ");
        }
    }
}





//write code for bubble, selection, insertion, count sort sort should be decending 


// public class SP_55 {

//     public static void selection_sort(int a[]){

//         for(int i=1;i<a.length-1;i++){
//             int small = 0;
//             for(int j=1;j<a.length-1-i;j++){
//                 if(a[j] < a[small]){
//                     small = j;
//                 }
//             }
//             int temp =  a[a.length-1-i];
//             a[a.length-1-i] = a[small];
//             a[small] = temp;
//         }

//     }

//     public static void insertion_sort(int a[]){
//         for(int i=1;i<a.length-1;i++){
//             int current = a[i];

//             int j=i-1;
//             while ( j >= 0 && current >= a[j]) {
//                 a[j+1] = a[j];
//                 j--;
//             }
//             a[j+1] = current;
//         }
//     }

//     public static void count_sort(int a[]){
//         int max = 0;
//         for(int i=0;i<a.length;i++){
//             max=Math.max(max, a[i]);
//         }

//         int count_array[] = new int[max+1];

//         for(int i=0;i<a.length;i++){
//             count_array[a[i]]++;
//         }

//         int main_array[] = new int[a.length];
//         int k = 0;

//         for(int i=count_array.length-1;i>=0;i--){
//             // if(count_array[i]==0){
//             //     continue;
//             // }

//             for(int j=count_array[i];j>0;j--){
//                     main_array[k] = i;
//                     k++;
//             }

//         }

//         for(int i=0;i<main_array.length;i++){
//             System.out.print(main_array[i]);
//         }
//     }


//     public static void main(String[] args) {
//         int number[] = {3,6,2,1,8,7,4,5,3,1};
//         count_sort(number);

//         // for(int i=0;i<number.length;i++){
//         //     System.out.print(number[i]);
//         // }
//     }
// }