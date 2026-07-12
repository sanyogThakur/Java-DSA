public class SP_62 {
    public static void main(String[] args) {
        String direction = "WNEENESENNN";
        int n = direction.length();
        int x = 0;
        int y = 0;

        for(int i=0;i<n;i++){
            if(direction.charAt(i) == 'N'){
                y++;
            }else if(direction.charAt(i) == 'S'){
                y--;
            }else if(direction.charAt(i) == 'E'){
                x++;
            }else{
                x--;
            }
        }

        int Ans = (int) Math.sqrt((Math.pow((x - 0), 2) + Math.pow((y - 0), 2)));

        System.out.println(Ans);
    }
}
