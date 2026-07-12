public class SP_58 {
    public static void main(String[] args) {
        int key = 7;
        int array[][] = {{1,2,3,7},{7,5,6,7}};
        int count = 0;

        for(int i=0;i<array.length;i++){
            for(int j=0;j<array[0].length;j++){
                if(key == array[i][j]){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
