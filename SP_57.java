public class SP_57 
{

    public static boolean search_sort_matrix(int a[][], int key){
        int row = 0;
        int col = a[0].length - 1;

        while (row < a.length && col >= 0) {
            if(key == a[row][col]){
                System.out.println("Key Found !!");
                return true;
            }

            else if(key < a[row][col]){
                col--;
            }

            else if(key > a[row][col]){
                row++;
            }
        }
        System.out.println("Key Not Found !!");
        return false;
    }

    public static void main(String[] args) {
        int matrix[][] = {{10,20,30,40},{15,25,35,45},{27,29,37,48},{32,33,39,50}};
        int key = 33;

        search_sort_matrix(matrix, key);

    }
}
