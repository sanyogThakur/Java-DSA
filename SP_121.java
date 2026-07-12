import java.util.ArrayList;

public class SP_121 {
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

        int max = 0;

        for(int i=0;i<=Bars.size()-1;i++){
            for(int j=i+1;j<=Bars.size()-1;j++){
                int min = Math.min(Bars.get(i), Bars.get(j));
                int width = j-i;
                int CurrentMax = width * min;
                max = Math.max(max, CurrentMax);
            }
        }

        System.out.print(max);
    }
}
