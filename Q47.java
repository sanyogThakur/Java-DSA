public class Q47 {
    public static void main(String[] args) {
        int number = 5;   
        int count = 0;

        // check each bit of the number
        for (int i = 0; i < 32; i++) {
            int bitmask = 1 << i;

            // if this bit is ON
            if ((number & bitmask) != 0) {
                count++;
            }
        }

        System.out.println("Number of 1's in binary representation: " + count);
    }
}


//Here are we using get method so we will check one bit at a time in if condition