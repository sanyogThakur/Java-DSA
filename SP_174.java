import java.util.Stack;

public class SP_174 {

    public static void nextGE_M1(int a[]){
        int NGE[] = new int[a.length];
        int n = a.length;

        for(int i=0;i<n;i++){
            int start = i+1;
            while(start != i){
                if(start == n){
                    start = start % n;
                }
                if(a[i] < a[start]){
                    NGE[i] = a[start];
                    break;
                }
                start++;
            }
            if(start == i){
                NGE[i] = -1;
            }
        }

        for(int i=0;i<NGE.length;i++){
            System.out.print(NGE[i]+" ");
        }

    }

    public static void nextGE_M2(int a[]){
        Stack<Integer> box = new Stack<>();
        int NGE[] = new int[a.length];
        int n = a.length;

        for(int i=(n*2)-1;i>=0;i--){

            while(!box.empty() && box.peek() <= a[i%n]){
                box.pop();
            }

            if(i<n){
                NGE[i] = (box.isEmpty()) ? -1 : box.peek();
            }

            box.push(a[i%n]);
        }

        for(int i=0;i<NGE.length;i++){
            System.out.print(NGE[i]+" ");
        }

    }


    public static void main(String[] args) {
        int element[] = {2,10,12,1,11};
        nextGE_M2(element);
    }
}
