import java.util.*;

public class SP_150 {

    public static int Max_water(int bars[]){
        Stack<Integer> Rstack = new Stack<>();
        Stack<Integer> Lstack = new Stack<>();

        int Rmax[] = new int[bars.length];
        int Lmax[] = new int[bars.length];
        
        //calculating Right Max Bars
        for(int i=Rmax.length-1;i>=0;i--){
            while (!Rstack.isEmpty() && bars[Rstack.peek()] <= bars[i]) {
                Rstack.pop();
            }
            if(Rstack.isEmpty()){
                Rstack.push(i);
                Rmax[i] = Rmax.length;
                continue;
            }
            Rmax[i] = Rstack.peek();
            Rstack.push(i); 
        }

        //calculating Left Max Bars
        for(int i=0;i<=Lmax.length-1;i++){
            while (!Lstack.isEmpty() && bars[Lstack.peek()] <= bars[i]) {
                Lstack.pop();
            }
            if(Lstack.isEmpty()){
                Lstack.push(i);
                Lmax[i] = -1;
                continue;
            }
            Lmax[i] = Lstack.peek();
            Lstack.push(i); 
        }

        int max = 0;
        for(int i=0;i<=bars.length-1;i++){
            if(Rmax[i] == bars.length || Lmax[i] == -1){
                continue;
            }
            int min = Math.min(bars[Lmax[i]], bars[Rmax[i]]);
            int height = min - bars[i];
            int width = 1;
            max += height * width;
        }
        return max;
    }

    public static void main(String[] args) {
        int bars[] = {5,2,1,4};
        System.out.println(Max_water(bars)); 
    }
}
