import java.util.*;

public class SP_177 {

    public static int subarrayRange_M1(int a[]){
        int sum = 0;
        int n = a.length;

        for(int i=0;i<n;i++){
            int max = a[i];
            int min = a[i];
            for(int j=i+1;j<n;j++){
                min = Math.min(min, a[j]);
                max = Math.max(max, a[j]);
                sum += max-min;
            }
        }
        return sum;
    }

    //M2

    public static int[] PSE(int a[]){
        Stack<Integer> box = new Stack<>();
        int pse[] = new int[a.length];

        for(int i=0;i<a.length;i++){
            int current = a[i];
            while(!box.isEmpty() && current < a[box.peek()]){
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

    public static int[] NSE(int a[]){
        Stack<Integer> box = new Stack<>();
        int nse[] = new int[a.length];

        for(int i=a.length-1;i>=0;i--){
            int current = a[i];
            while(!box.isEmpty() && current <= a[box.peek()]){
                box.pop();
            }

            if(box.isEmpty()){
                nse[i] = a.length;
            }else{
                nse[i] = box.peek();
            }
            box.push(i);
        }
        return nse;
    }

    public static int subarrayMin(int a[]){
        int n = a.length;
        int pse[] = PSE(a);
        int nse[] = NSE(a);
        int sum = 0;

        for(int i=0;i<n;i++){
            int left = i - pse[i];
            int right = nse[i] - i;
            int Nosubarry = left * right;
            int contribution = a[i] * Nosubarry;
            sum += contribution;
        }
        return sum;
    }
        
        // Calculating Maximum
        public static int[] PGE(int a[]){
        Stack<Integer> box = new Stack<>();
        int pge[] = new int[a.length];

        for(int i=0;i<a.length;i++){
            int current = a[i];
            while(!box.isEmpty() && current > a[box.peek()]){
                box.pop();
            }

            if(box.isEmpty()){
                pge[i] = -1;
            }else{
                pge[i] = box.peek();
            }
            box.push(i);
        }
        return pge;
    }

    public static int[] NGE(int a[]){
        Stack<Integer> box = new Stack<>();
        int nge[] = new int[a.length];

        for(int i=a.length-1;i>=0;i--){
            int current = a[i];
            while(!box.isEmpty() && current >= a[box.peek()]){
                box.pop();
            }

            if(box.isEmpty()){
                nge[i] = a.length;
            }else{
                nge[i] = box.peek();
            }
            box.push(i);
        }
        return nge;
    }

    public static int subarrayMax(int a[]){
        int n = a.length;
        int pse[] = PGE(a);
        int nse[] = NGE(a);
        int sum = 0;

        for(int i=0;i<n;i++){
            int left = i - pse[i];
            int right = nse[i] - i;
            int Nosubarry = left * right;
            int contribution = a[i] * Nosubarry;
            sum += contribution;
        }
        return sum;
    }

    public static int subarrayRange_M2(int a[]){
        int TotalMin = subarrayMin(a);
        int TotalMax = subarrayMax(a);
        int sum = TotalMax - TotalMin;
        return sum;
    }

    public static void main(String[] args) {
        int arr[] = {1,4,3,2};

        System.out.println(subarrayRange_M2(arr));
    } 
}
