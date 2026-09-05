public class SP_196 {

    public static int Binary(int arr[], int key ,int si, int ei){
        if(si > ei){
            return -1;
        }

        int mid = si+(ei-si)/2;

        if(key == arr[mid]){
            return mid;
        }

        //Left Recurvise Call
        if(mid > key){
            return Binary(arr, key, si, mid-1);
        }

        //Right Recurvise Call

        return Binary(arr, key, mid+1, ei);
    }

    public static void main(String[] args) {
        int arr[] = {5,1,3,9,1,25,4,7};

        System.out.println(Binary(arr, 4, 0, arr.length));
    }
}
