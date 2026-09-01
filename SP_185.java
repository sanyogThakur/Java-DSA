import java.util.Arrays;
import java.util.Comparator;

public class SP_185 {

    public static int Knapsack_Alreadysorted(int value[], int weight[], int w){
        int ratio[] = new int[value.length];
        int total = 0;
        int capacity = 0;

        for(int i=0;i<ratio.length;i++){
            ratio[i] = (value[i]/weight[i]);
        }

        for(int i=0;i<ratio.length;i++){
            if(capacity >= w){
                break;
            }
            int remaining = w-capacity;
            capacity += (remaining >= weight[i])? weight[i] : remaining;
            total += (remaining >= weight[i])? value[i] : ratio[i] * remaining;
        }

        return total;
    }

    public static int Knapsack_M2(int value[], int weight[], int w){
        //sorting part

        double ratio[][] = new double[value.length][2];

        for(int i=0;i<value.length;i++){
            ratio[i][0] = i;
            ratio[i][1] = (value[i]/(double)weight[i]);
        }

        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        //Calculating Total Value/Profit
        int capacity = w;
        int total = 0;
        for(int i = ratio.length-1;i>=0;i--){

            int idx = (int)ratio[i][0];
            if(capacity>=weight[idx]){
                total += value[idx];
                capacity -= weight[idx];
            }else{
                //fraction part 
                total += (ratio[i][1]) * capacity;
                capacity = 0;
                break;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        int value[] = {60,100,120};
        int weight[] = {10,20,30};
        int w = 50;

        System.out.println(Knapsack_M2(value, weight, w));

    }
}
