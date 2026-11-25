public class SP_203 {

    public static void Bubble(int arr[], int r, int c){
        if(r == 0){
            return; 
        }

        if(c < r-1){
            if(arr[c] > arr[c+1]){
                int temp = arr[c];
                arr[c] = arr[c+1];
                arr[c+1] = temp;
            }
            Bubble(arr, r, c+1);
        }else{
            Bubble(arr, r-1, 0);
        }
    }

    public static void Selection(int arr[], int r, int c, int smallest){
        if(r == 0){
            return; 
        }

        if(c < r-1){
            if(arr[c] > arr[c+1]){
                smallest = c+1;
            }
            Bubble(arr, r, c+1);
        }else{
            int temp = arr[smallest];
            arr[smallest] = arr[c];
            arr[c] = temp;
            Bubble(arr, r-1, 0);
        }
    }


    public static void main(String[] args) {
        int arr[] = {5,4,3,2,1};
        Selection(arr, 5, 0, Integer.MAX_VALUE);

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}