// // print all binary string of size n without consecutive onces 

// public class BinaryStringProblem {

//     public static void printbinastring(int n, int lastplace, String str) {

//         // Base case
//         if (n == 0) {
//             System.out.println(str);
//             return;
//         }

//         if (lastplace == 0) {
//             printbinastring(n - 1, 0, str + "0");
//             printbinastring(n - 1, 1, str + "1");
//         } else {
//             printbinastring(n - 1, 0, str + "0");
//         }
//     }

//     public static void main(String[] args) {
//         printbinastring(3, 0, "");
//     }
// }