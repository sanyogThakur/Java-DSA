public class SP_83 {

    public static int Fist_occurence(int a[],int i,int key){
        if(i == a.length - 1){
            return -1;
        }
        if(a[i] == key){
            return i;
        }

        return Fist_occurence(a, i+1, key);
    }

    public static void main(String[] args) {
        int array[] = {1,2,3,4,5,2,4};
        int key = 4;

        System.out.println(Fist_occurence(array, 0, key));
    }
}
