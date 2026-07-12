import java.util.*;

public class SP_146 {

    public static int MaxArea(int a[]){
        Stack<Integer> box = new Stack<>();

        int NSL[] = new int[a.length];
        int NSR[] = new int[a.length];

        //Next Smaller Left
        for(int i=0;i<=a.length-1;i++){
            int element = -1;
            while (!box.isEmpty() && a[i] <= a[box.peek()]) {
                box.pop();
            }
            if(box.isEmpty()){
                NSL[i] = element;
            }else{
                NSL[i] = box.peek();
            }

            box.push(i);
        }

        //Next Smaller Right
        box = new Stack<>();
        for(int i=a.length-1;i>=0;i--){
            int element = a.length;
            while (!box.isEmpty() && a[i] <= a[box.peek()]) {
                box.pop();
            }
            if(box.isEmpty()){
                NSR[i] = element;
            }else{
                NSR[i] = box.peek();
            }

            box.push(i);
        }

        int Maxarea = 0;
        int currentMax = 0;

        for(int i=0;i<=a.length-1;i++){
            int height = a[i];
            int width = (NSR[i] - NSL[i]) - 1;

            currentMax = height * width;

            Maxarea = Math.max(currentMax, Maxarea);
        }

        return Maxarea;
    } 

    public static void main(String[] args) {
        int height[] = {2,1,5,6,2,3};

        System.out.println(MaxArea(height));
    }
}
