public class SP_199 {

    public static Boolean LinearSea(int arr[], int key, int pointer){
        if(pointer >= arr.length){
            return false;
        }

        return (arr[pointer] == key) || LinearSea(arr, key, ++pointer);
    }

    public static void main(String[] args) {
        int arr[] = {1,54,465,52,696,45};

        System.out.println(LinearSea(arr, 52, 0));
    }
}
