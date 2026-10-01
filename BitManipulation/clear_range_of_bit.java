public class clear_range_of_bit {
    public static int clearbits(int n , int i) {
        int bitMask=(~0) << i;
        return n & bitMask;
    }
    public static void main(String[] args) {
        System.out.println(clearbits(15, 2));
    }
}
// Ans 12