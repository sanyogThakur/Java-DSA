public class SP_100 {

    // Brute Force
    // public static int inversion(int a[]){
    //     int count = 0;

    //     for(int i=0;i<a.length;i++){
    //         for(int j=i+1;j<a.length;j++){
    //             if(a[i] > a[j]){
    //                 count++;
    //             }
    //         }
    //     }
    //     return count;
    // }


// imp --> The merge step only counts inversions where:
        // one element is in the left half
        // and
        // the other is in the right half
        // These are called cross inversions

                        //Modified Merge Sort Approach for Inversion Count

    // Divide the array into two halves, just like Merge Sort.
    // Recursively count inversions in the left half.
    // Recursively count inversions in the right half.
    // During the merge step, count the inversions that occur between the left and right halves (called cross inversions).

    // While merging:

    // If left[i] <= right[j], place left[i] in the merged array because no inversion exists.
    // If left[i] > right[j], then an inversion exists.
    // Since the left half is already sorted, all elements from index i to mid in the left half will also be greater than right[j].Therefore, add:mid - i + 1

    // to the inversion count.

    // Continue merging until both halves are completely merged.

    // The final inversion count is:

    // Inversions in Left Half
    // Inversions in Right Half
    // Cross Inversions during Merge

    //In short actually we are using merge sort to sort element in that process we calculate inverstion


    
    //Divide & Conquer Algo
    public static int inversion(int a[], int si, int ei){
        if(si >= ei){
            return 0;
        }

        int mid = si+(ei-si)/2;

        int inverCount = 0;

        inverCount += inversion(a, si, mid);
        inverCount += inversion(a, mid+1, ei);

        inverCount += Counter(a, si, mid, ei);

        return inverCount;
    }

    public static int Counter(int a[], int si, int mid, int ei){
        int i = si;
        int j = mid+1;
        int k = 0;

        int temp[] = new int[ei-si+1];
        int inver = 0;

        while (i <= mid && j <= ei) {

            if(a[i] <= a[j]){
                temp[k++] = a[i++];
            }else{

                inver += (mid-i+1); //Q-inversion can get doulbe count ?
                                    //Ans-No, each iteration place one element so no doulbe count and going up in levels the right elements becomes left. 
                temp[k++] = a[j++];
            }
        }

        //left element's
        while(i<=mid){
            temp[k++] = a[i++];
        }   

        //right element's
        while (j<=ei) {
            temp[k++] = a[j++];
        }

        for(int l=0;l<=temp.length-1;l++){
            a[si++] = temp[l];
        }

        return inver;
} 

    public static void main(String[] args) {
        int nums[] = {2,4,1,3,5};

        // System.out.print(inversion(nums));
        System.out.print(inversion(nums, 0, nums.length-1));
    }
}
