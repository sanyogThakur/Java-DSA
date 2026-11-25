import java.util.Arrays;

public class SP_204 {

    public static int[] MergeSort(int[] arr){
        if(arr.length == 1){
            return arr;
        }

        //Calculating Mid
        int Mid = arr.length/2;

        //Left Sort
        int[] Left = MergeSort(Arrays.copyOfRange(arr, 0, Mid));
        int[] Right = MergeSort(Arrays.copyOfRange(arr, Mid, arr.length));

        //Main Merge Step
        return Merge(Left, Right);
    }

    public static int[] Merge(int[] Left, int[] Right){
        int[] mix = new int[Left.length + Right.length];
        int i = 0;
        int j = 0;
        int k = 0;

        //Merge An Sorting Both Left And Right
        while(i < Left.length && j < Right.length){
            if(Left[i] < Right[j]){
                mix[k] = Left[i];
                i++;
                k++;
            }else{
                mix[k] = Right[j];
                j++;
                k++;
            }
        }

        //Remaining Left Part
        while(i < Left.length){
            mix[k] = Left[i];
            i++;
            k++;
        }

        //Remaining Right Part
        while(j < Right.length){
            mix[k] = Right[j];
            j++;
            k++;
        }

        return mix;
    }

    public static void main(String[] args) {
        int[] arr = {5,1,7,963,12,0};

        int[] Ans = MergeSort(arr);

        for(int i=0;i<Ans.length;i++){
            System.out.print(Ans[i]+" ");
        }
    }
}
