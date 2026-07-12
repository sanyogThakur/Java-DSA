public class SP_104 {

    public static void Find_flips(int start, int end){
        int count = 0;
        int ans = start ^ end;

        while(ans != 0){
            ans = ans & ans - 1;
            count++;
        }

        System.out.println(count);
    }

    public static void main(String[] args) {
        Find_flips(10, 7);
    }
}
