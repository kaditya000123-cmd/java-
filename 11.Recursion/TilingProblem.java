// // given a "2 * n " board and tiles of size "2 * 1" count the number of ways to tile the given board using 2*1 tiles .
// //(a tile can either be placed horizontally or vertically).

// public class TilingProblem{
//     public static int tilingproblem(int n) {
//         // basecase
//         if(n == 0 || n == 1) {
//             return 1;
//         }
//         //kamm
//         //vertical choice
//         int fnm1 = tilingproblem(n-1);
//         // horizontal choice 
//         int fnm2 = tilingproblem(n-2);
//         int totways= fnm1+fnm2;
//         return  totways;
//     }
//     public static void main(String[] args) {
//         System.out.println(tilingproblem(6));
//     }
// }

