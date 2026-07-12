public class SP_51 {

    // when we use outer loop in array when we want to perform operation each element but to select element we use inner loop.

    public static void bubble_sort(int a[]) {

        for(int i=0;i<a.length-1;i++){

            for(int j=0;j<a.length-1-i;j++){
                int temp = 0;

                if(a[j+1] < a[j]){
                    temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }

            }
        }
    }

    public static void main(String[] args) {
        int number[] = {5,4,1,3,2};
        bubble_sort(number);
        
        for(int i=0;i<number.length;i++){
            System.out.print(number[i]);
        }
    }
}
