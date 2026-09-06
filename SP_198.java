public class SP_198 {

    public static Boolean Sort(int arr[], int pointer){
        if(pointer == arr.length-1){
            return true;
        }

        return (arr[pointer] <= arr[pointer+1]) && Sort(arr, ++pointer);
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8,9,10};

        System.out.println(Sort(arr, 0));

    }
}
