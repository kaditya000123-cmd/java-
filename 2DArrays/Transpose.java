// public class Transpose {
//     public static int[][] transpose(int [][]matrix) {
//         int n = matrix.length;
//         int m = matrix[0].length;
//         int ans[][] = new int[m][n];

//         for(int i = 0; i < n; i++) {
//             for(int j = 0; j < m; j++) {
//                 ans[j][i] = matrix[i][j];
//             }
//         }
//         return ans;
//     }

//     public static void main(String[] args) {
//         int matrix[][] = {
//             {2,4,1,15},
//             {19,11,16,5},
//             {25,18,13,3},
//             {26,29,7,14},
//         };

//         int result[][] = transpose(matrix);

//         // Properly print the matrix
//         for(int i = 0; i < result.length; i++) {
//             for(int j = 0; j < result[0].length; j++) {
//                 System.out.print(result[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
// }