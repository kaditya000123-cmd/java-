// anagrams -->> same characters but in different order it said to be anagrams.
// s1 = eat
//s2 =tea 
// s1 and s2 are called anagrams

// import java.util.Arrays;

// public class Anagrams {
//     public static void main(String[] args) {
//         String S1="eat";
//         String S2="tea";
//         char[]s1Arr=S1.toCharArray();
//         char[]s2Arr=S2.toCharArray();
//         System.out.println(Arrays.equals(s1Arr, s2Arr));
//     }
    
// }
import java.util.Arrays; 
public class Anagrams { 
    public static void main(String[] args) { 
        String S1="eat"; 
        String S2="tea"; 
        char[] s1Arr = S1.toCharArray(); // Declared as s1Arr (lowercase 's')
        char[] s2Arr = S2.toCharArray(); // Declared as s2Arr (lowercase 's')
        
        // Correct usage with lowercase variable names:
        System.out.println(Arrays.equals(s1Arr, s2Arr)); 
    } 
}
