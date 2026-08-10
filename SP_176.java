import java.util.Stack;

public class SP_176 {

    // public static int subArray_M1(int a[]){
    //     int sum = 0;

    //     for(int i=0;i<a.length;i++){          //i → starting point, j → ending poin, k → find minimum between i and j
    //         int min = a[i];                   // solve using 3 for loop
    //         for(int j=i;j<a.length;j++){
    //             for(int k=i;k<=j;k++){
    //                 min = Math.min(min, a[k]);
    //             }
    //             sum += min;
    //         }
    //     }
    //     return sum;
    // }

    public static int subArray_M1(int a[]){
        int sum = 0;
        for(int i=0;i<a.length;i++){
            int min = a[i];
            for(int j=i;j<a.length;j++){
                min = Math.min(min, a[j]);
                sum+=min;
            }
        }
        return sum;
    }

    public static int[] NSE(int a[]){
        int n = a.length;
        int nse[] = new int[n];
        Stack<Integer> box = new Stack<>();

        for(int i=n-1;i>=0;i--){
            int current = a[i];
            while(!box.isEmpty() && a[box.peek()] > current){
                box.pop();
            }
            if(box.isEmpty()){
                nse[i] = n;
            }else{
                nse[i] = box.peek();
            }
            box.push(i);
        }
        return nse;
    }

        public static int[] PSE(int a[]){
        int n = a.length;
        int pse[] = new int[n];
        Stack<Integer> box = new Stack<>();

        for(int i=0;i<n;i++){
            int current = a[i];
            while(!box.isEmpty() && a[box.peek()] >= current){
                box.pop();
            }
            if(box.isEmpty()){
                pse[i] = -1;
            }else{
                pse[i] = box.peek();
            }
            box.push(i);
        }
        return pse;
    }

    public static int subArray_M2(int a[]){
        int n=a.length;
        int nse[] = NSE(a);
        int pse[] = PSE(a);
        int sum = 0;

        for(int i=0;i<n;i++){
            int right = i - pse[i];
            int left = nse[i] - i;
            int total = right * left;
            int contribution = a[i] * total;
            sum += contribution;
        }
        return sum;
    }

    public static void main(String[] args) {
        int a[] = {3,1,2};
        System.out.println(subArray_M2(a));
    }
}
