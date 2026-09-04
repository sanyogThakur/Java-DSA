import java.util.Arrays;

public class SP_190 {

    public static int chocolateCut(int m, int n, int h[], int v[]){
        //m & n are useless
        int first = h.length-1;
        int second = v.length-1;
        int cost = 0;
        int Hcuts = 1;
        int Vcuts = 1;

        //sorting part
        Arrays.sort(h);
        Arrays.sort(v);

        //Cuting Part Of V & H Until Both Have Value
        while((first != -1) && (second != -1)){
            //vertical cut
            if(h[first] <= v[second]){
                cost += (Hcuts*v[second]);
                Vcuts++;
                second--; 
            }else{
                cost += (Vcuts*h[first]);
                Hcuts++;
                first--;
            }
        }

        //Remaining Part H Or V

        //Vertical Part
        while(second != -1){
            cost += (Hcuts*v[second]);
            Vcuts++;
            second--;
        }

        //Horizontal Part
        while(first != -1){
            cost += (Vcuts*h[first]);
            Hcuts++;
            first--;
        }

        return cost;
    }

    public static void main(String[] args) {
        int m = 6;
        int n = 4;

        int vertical[] = {4,3,2,1,1};
        int horizontal[] = {4,2,1};

        System.out.println(chocolateCut(m, n, horizontal, vertical));
    }
}
