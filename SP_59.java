public class SP_59 {
    public static void main(String[] args) {
        int sum = 0;
        int array[][] = {{1,2,3,4},{5,5,5,5},{6,7,8,9}};

        // for(int i=0;i<array.length;i++){
        //     for(int j=0;j<array[0].length;j++){
        //         if(i==1){
        //             sum += array[i][j];
        //         }
        //     }
        // }

        int key_col = 2-1; // n-1 N will user ask

        for(int i=0;i<array[0].length;i++){
            sum += array[key_col][i];
        }
        
        System.out.println(sum);
    }
}
