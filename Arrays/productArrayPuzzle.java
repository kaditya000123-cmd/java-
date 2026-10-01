// public class productArrayPuzzle {
//     public static void main(String[] args) {
//         // You must define the input array first
//         int[] nums = {10, 20,30,40,50}; 
//         int n = nums.length;
//         int[] res = new int[n];

//         for (int i = 0; i < n; i++) {
//             int product = 1;
//             for (int j = 0; j < n; j++) {
//                 if (j != i) {
//                     // Use nums[j] because 'arr' was not defined
//                     product = product * nums[j]; 
//                 }
//             }
//             res[i] = product;
//         }
        
//         // Print the result to verify
//         for (int val : res) System.out.print(val + " ");
//     }
// }




// import java.util.Arrays;

// public class productArrayPuzzle {
//     public static void main(String[] args) {
//         int[] nums = {10, 20, 30, 40, 50};
//         int n = nums.length;
//         int[] res = new int[n];

//         int[] prefix = new int[n];
//         int[] suffix = new int[n];

//         // Left products
//         prefix[0] = 1;
//         for (int i = 1; i < n; i++) {
//             prefix[i] = prefix[i - 1] * nums[i - 1];
//         }

//         // Right products
//         suffix[n - 1] = 1;
//         for (int i = n - 2; i >= 0; i--) {
//             suffix[i] = suffix[i + 1] * nums[i + 1];
//         }

//         // Final result
//         for (int i = 0; i < n; i++) {
//             res[i] = prefix[i] * suffix[i];
//         }

//         System.out.println(Arrays.toString(res));
//     }
// }
