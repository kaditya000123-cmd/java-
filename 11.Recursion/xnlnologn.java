public class xnlnologn { 
    public static int optimizedPower(int a, int n) { 
        if (n == 0) { 
            return 1; 
        } 
        
        int halfPower = optimizedPower(a, n / 2); 
        int halfPowerSq = halfPower * halfPower; 

        // If n is odd, multiply by 'a' one more time
        if (n % 2 != 0) { 
            halfPowerSq = a * halfPowerSq; 
        } 
        
        return halfPowerSq; // Return the squared result, not the half power
    } 

    public static void main(String args[]) { 
        int a = 2; 
        int n = 5; 
        System.out.println(optimizedPower(a, n)); // Output: 32
    }
}
