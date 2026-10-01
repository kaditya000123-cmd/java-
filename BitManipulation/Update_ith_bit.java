public class Update_ith_bit {

    // Function to clear ith bit
    public static int clearIthBit(int n, int i) {
        int bitMask = ~(1 << i);
        return n & bitMask;
    }

    // Function to update ith bit
    public static int updateIthBit(int n, int i, int newBit) {
        // Step 1: clear ith bit
        n = clearIthBit(n, i);

        // Step 2: set new bit
        int bitMask = newBit << i;

        return n | bitMask;
    }

    public static void main(String[] args) {
        System.out.println(updateIthBit(10, 2, 1)); // Example
    }
}