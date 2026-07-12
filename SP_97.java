public class SP_97 {

    public static int Sear_Rotated_Arr(int a[], int low, int high, int t){
        int i = low;
        int j = high;

        if(i > j){
            return -1;
        }

        //mid
        int mid = i+(j-i)/2;

        // found element
        if(a[mid] == t){
            return mid;
        }
        //line 1 
        if(a[i] <= a[mid]){

            //left
            if(a[i] <= t && t <= a[mid]){
                return Sear_Rotated_Arr(a, i, mid-1, t);
            }
            //right
            else{
                return Sear_Rotated_Arr(a, mid+1, j, t);
            }
        }
        // line 2 
        else{
            //right
            if(a[mid] <= t && t <= a[j]){
                return Sear_Rotated_Arr(a, mid+1, j, t);
            }
            //left
            else{
                return Sear_Rotated_Arr(a, i, mid-1, t);
            }
        }
    } 

    public static void main(String[] args) {
        int arr[] = {4,5,6,7,0,1,2};
        int target = 0;
        System.out.println(Sear_Rotated_Arr(arr, 0, arr.length-1, target) + " Index");
    }
}
