import java.util.ArrayList;

public class SP_125 {

    public static Boolean Finder(ArrayList <Integer> num, int target){
        int bp = -1;
        int n = num.size();

        for(int i=0;i<=num.size()-1;i++){
            if(num.get(i) > num.get(i+1)){
                bp = i;
                break;
            }
        }

        int LP = bp+1;
        int RP = bp;

        while (LP != RP) {
            if(num.get(LP) + num.get(RP) == target){
                return true;
            }
            else if(num.get(LP) + num.get(RP) > target ){
                RP = (RP + n - 1)%n;
            }else{
                LP = (LP+1)%n;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        ArrayList <Integer> num = new ArrayList<>();

        num.add(11);
        num.add(15);
        num.add(6);
        num.add(8);
        num.add(9);
        num.add(10);

        System.out.println(Finder(num, 16));
    }
}
