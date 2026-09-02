import java.util.Arrays;
import java.util.Collections;

public class SP_188 {

    public static int IndianCoin(int coins[], int v){
        //sorting part in biggest note to smallest

        Arrays.sort(coins);

        //Calculating Minimum Notes

        int min = 0;

        int i=coins.length-1;
        while(i != 0 && v != 0){
            if(coins[i] <= v){
                v = Math.abs(coins[i] - v);
                min++;
                continue;
            }
            i--;
        }

        return min;
    }

    public static void main(String[] args) {
        int coins[] = {1,2,5,10,20,50,100,500,2000};

        System.out.println(IndianCoin(coins, 590));
    }
}
