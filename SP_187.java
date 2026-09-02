import java.util.Comparator;
import java.util.Arrays;

public class SP_187 {

    public static int chainOfPairs(int Pairs[][]){
        //sorting part of pair End element

        Arrays.sort(Pairs, Comparator.comparingDouble(o -> o[1]));

        //Calculating Chain
        int LastPairEnd = Pairs[0][1];
        int Chain = 1;

        for(int i=1;i<Pairs.length;i++){
            if(LastPairEnd < Pairs[i][0]){
                LastPairEnd = Pairs[i][1];
                Chain++;
            }
        }
        return Chain;
    }

    public static void main(String[] args) {
        int Pairs[][] = {{5,24},{39,60},{5,28},{27,40},{50,90}};

        System.out.println(chainOfPairs(Pairs));
    }
}
