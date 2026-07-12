import java.util.ArrayList;

public class SP_122 {

    public static int MaxWater(ArrayList <Integer> Bars){
        int max_water = 0;
        int LP = 0;
        int RP = Bars.size()-1;

        while (LP < RP) {
            int height = Math.min(Bars.get(LP), Bars.get(RP));
            int width = RP - LP;
            int currentWater = height * width;
            max_water = Math.max(max_water, currentWater);

            if(Bars.get(LP) < Bars.get(RP)){
                LP++;
            }else{
                RP--;
            }
        }
        return max_water;
    }

    public static void main(String[] args) {
        ArrayList <Integer> Bars = new ArrayList<>();

        Bars.add(1);
        Bars.add(8);
        Bars.add(6);
        Bars.add(2);
        Bars.add(5);
        Bars.add(4);
        Bars.add(8);
        Bars.add(3);
        Bars.add(7);

        System.out.print(MaxWater(Bars));
    }
}