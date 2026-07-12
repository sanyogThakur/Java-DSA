public class SP_99 {

    //Brute Force Approach

    // public static int majorityElement(int a[]){

    //     int majority_mark = a.length/2;

    //     for(int i=0;i<a.length;i++){
    //         int count = 0;
    //         for(int j=0;j<a.length;j++){
    //             if(a[i] == a[j]){
    //                 count++;
    //             }
    //         }
    //         if(majority_mark<count){
    //             return a[i];
    //         }
    //     }
    //     return -1;
    // }



    
    //Divide & Conquer Algorithm
    public static int majorityElement(int num[], int lo, int hi){
        //base case
        if(lo == hi){
            return num[lo];
        }

        //main work
        int mid = lo+(hi-lo)/2;

        //Do Recursive Work
        int left = majorityElement(num, lo, mid);
        int right = majorityElement(num, mid+1, hi);

        // If both halves agree & this condition only use for when majority element is same because it's on base case in both half to reture fast, this if condition is use mostly in base case to reture fast this is like blind check
        if(left == right){
            return left;
        }

        //In above (if) condition fails in both halves then now we have to count which majority element is there actually we can remove (IF) condition still code runs smoothly
        int leftcheck = check(num, lo, hi, left);
        int rightcheck = check(num,lo,hi,right);

        // Return the one with higher frequency
        int ans = leftcheck > rightcheck ? left : right ; 

        return ans;
    }

    public static int check(int a[], int lo, int hi, int no){
        int count = 0;

        for(int i=lo;i<=hi;i++){
            if(a[i]==no){
                count++;
            }
        }
        return count;
    }


    public static void main(String[] args){
        int num[] = {2,2,1,1,1,1,1,2,2};

        System.out.print(majorityElement(num, 0,num.length-1));
    }
}