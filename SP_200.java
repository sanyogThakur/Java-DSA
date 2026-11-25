public class SP_200{

    public static int BinarySearRotated(int arr[], int key, int si, int ei){
        if(si > ei){
            return -1;
        }

        int mid = si+(ei-si)/2;

        if(arr[mid] == key){
            return mid;
        }

        //1st Half Checking Whether Sorted Or Not
        if(arr[si] < arr[mid]){
            if(key > arr[si] && key < arr[mid]){
                ei = mid-1;
                return BinarySearRotated(arr, key, si, ei);
            }
            else{
                si = mid+1;
                return BinarySearRotated(arr, key, si, ei);
            }
        }
        //2nd Half (That Means That 1st Half Was Not Even Sorted)
        else{
            if(key > arr[mid] && key < arr[ei]){
                si = mid+1;
                return BinarySearRotated(arr, key, si, ei);
            }
            else{
                ei = mid-1;
                return BinarySearRotated(arr, key, si, ei);
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {4,5,6,7,0,1,2};

        System.out.println(BinarySearRotated(arr, 2, 0, arr.length-1));
    }
}