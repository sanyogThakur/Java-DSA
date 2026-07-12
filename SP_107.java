public class SP_107 {

    public static int Find_single_M1(int a[]){
        
        // Method-1 
        // Here we Start i from index 1 because Question have Three Common Number's So we have middle index of that Common group and check middle - 1 index So if a Single Number come's in over Array that Sequces breaks  

        for(int i=1;i<a.length;i=i+3){
            if(a[i] != a[i-1]){
                return a[i-1];
            }
        }
        return a[a.length-1];
    }

    public static int Find_single_M2(int a[]){
        // If you dont understand then dryrun every array element
        int n = a.length - 1;
        int one_s = 0;
        int two_s = 0;

        for(int i=0;i<=n;i++){
            one_s = (one_s ^ a[i]) & (~(two_s));
            two_s = (two_s ^ a[i]) & (~(one_s));
        }
        return one_s;
    }



    public static void main(String[] args){
        int nums[] = {4,4,4,5,5,5,2};
        System.out.println(Find_single_M2(nums));
    }
}