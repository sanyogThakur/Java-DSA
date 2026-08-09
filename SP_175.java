import java.util.Stack;

public class SP_175 {

    public static void PrevSE_M1(int a[]){
        int arr[] = new int[a.length];

        for(int i=0;i<a.length;i++){
            int start = 0;
            int end = i-1;
            int minimum = Integer.MAX_VALUE;
            while (start <= end) {
                minimum = Math.min(a[start], minimum);
                start++;
            }

            if(minimum != Integer.MAX_VALUE){
                arr[i] = minimum;
            }else{
                arr[i] = -1;
            }
        }

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void PrevSE_M2(int a[]){
        int arr[] = new int[a.length];
        Stack<Integer> box = new Stack<>();

        for(int i=0;i<a.length;i++){

            while(!box.isEmpty() && a[i] < box.peek()){
                box.pop();
            }

            if(box.empty()){
                arr[i] = -1;
            }else{
                arr[i] = box.peek();
            }

            box.push(a[i]);
        }

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        int element[] = {4,5,2,10,8};

        PrevSE_M2(element);
    }
}
