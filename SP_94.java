public class SP_94 {

    public static void towerOfHanoi(int n, String source, String helper, String destination){
        if(n == 1){
            System.out.println("Transfer Disk " + n + " From " + source + " To " + destination);
            return;
        }

        // step 1
        towerOfHanoi(n-1, source, destination, helper);

        // step 2
        System.out.println("Transfer Disk " + n + " From " + source + " To " + destination);

        // step 3
        towerOfHanoi(n-1, helper, source, destination);
    }

    public static void main(String[] args) {
        int n = 3;
        towerOfHanoi(n, "S", "H", "D");
    }
}