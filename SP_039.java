public class SP_039{

    public static void Reverse_array(int a[]){
        int start_index = 0;
        int end_index = a.length -1;
        int temp = 0;

        while (start_index < end_index) {
            temp = a[end_index];
            a[end_index] = a[start_index];
            a[start_index] = temp;

            start_index++;
            end_index--;
        }

    }
    public static void main(String[] args) {
        int number[] = {1,2,3,4,5};

        Reverse_array(number);

        for(int i=0;i<number.length;i++){
            System.out.print(number[i]+" ");
        }
    }
}