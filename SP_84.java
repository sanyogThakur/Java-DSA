public class SP_84 {

    // public static int Last_occurence(int a[], int i, int key){
    //     if(i < 0){
    //         return -1;
    //     }
    //     if(a[i] == key){
    //         return i;
    //     }

    //     return Last_occurence(a, i-1, key);
    // }

    public static int Last_occurence(int a[], int i, int key){
        if(i == a.length-1){
            return -1;
        }
        //here we going in last then backward to check key
        int isFound = Last_occurence(a, i+1, key);


        if(isFound == -1 && key == a[i]){
            return i;
        }

        return isFound;
    }

    public static void main(String[] args) {
        int array[] = {1,2,3,4,5,1,2,3,4,5};
        int key = 4;

        // System.out.println(Last_occurence(array, array.length-1, 4));

        System.out.println(Last_occurence(array, 0, key));
    }
}
