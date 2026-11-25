import java.util.ArrayList;

public class SP_210 {

    public static ArrayList<ArrayList<Integer>> Dice(int face, int target, ArrayList<Integer> Al,ArrayList<ArrayList<Integer>> MainList){
        if(target == 0){
            MainList.add(new ArrayList<>(Al));
            return MainList;
        }

        for(int i=1;i<=face && i<=target;i++){
            Al.add(i);
            Dice(face, target-i, Al, MainList);
            Al.remove(Integer.valueOf(i));
        }

        return MainList;
    }

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> Ans = Dice(6, 4, new ArrayList<>(), new ArrayList<>());

        while (!Ans.isEmpty()) {
            System.out.println(Ans.remove(0));
        }
    }
}