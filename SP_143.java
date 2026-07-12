import java.util.*;

public class SP_143 {

    //Brute Force
    public static void Greater_M1(int arr[], int Next_Greater[]){

        for(int i=0;i<=arr.length-2;i++){
            int maxEle = -1;
            for(int j=i+1;j<=arr.length-1;j++){
                if(arr[i] < arr[j]){
                    maxEle = arr[j];
                    break;
                }
            }
            Next_Greater[i] = maxEle;
        }

        Next_Greater[Next_Greater.length-1] = -1;
    }

    public static void Greater_M2(int arr[], int Next_Greater[]){
        Stack<Integer> box1 = new Stack<>();

        //only acting as pointer for each element/value
        for(int i=arr.length-1;i>=0;i--){

            int decider = -1;
            //while gone iterate our array to find or to sort biggest value
            while (!box1.isEmpty() && arr[i] > arr[box1.peek()]) {
                box1.pop();
            }

            //Either my loop out (stack empty) else a bigger number then (array i) 
            if(box1.isEmpty()){
                Next_Greater[i] = decider; 
            }else{
                Next_Greater[i] = arr[box1.peek()];
            }

            box1.push(i);
        }
    }

    //Optimize Method with Stack


    public static void main(String[] args) {
        int arr[] = {6,8,0,1,3};
        int Next_Greater[] = new int[arr.length];

        Greater_M2(arr, Next_Greater);

        for(int i=0;i<=Next_Greater.length-1;i++){
            System.out.print(Next_Greater[i]+" ");
        }
    }
}
