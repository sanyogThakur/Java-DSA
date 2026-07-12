public class SP_25 {

    public static int Count_Avg(int x, int y, int z){
        int Avg = (x+y+z)/3;
        return Avg;
    }

    public static void main(String[] args) {
        int Ans = Count_Avg(5, 5, 5);
        System.out.println(Ans);
    }
}
