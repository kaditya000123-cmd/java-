// public class TransposeSwapMethod {
//     public static void transpose(int matrix[][]) {
//         int n = matrix.length;

//         for(int i = 0; i < n; i++) {
//             for(int j = i; j < n; j++) {
//                 // swap matrix[i][j] with matrix[j][i]
//                 int temp = matrix[i][j];
//                 matrix[i][j] = matrix[j][i];
//                 matrix[j][i] = temp;
//             }
//         }
//     }

//     public static void main(String[] args) {
//         int matrix[][] = { 
//             {2,4,1,15},
//             {19,11,16,5},
//             {25,18,13,3},
//             {26,29,7,14},
//         };

//         transpose(matrix);

//         // print matrix
//         for(int i = 0; i < matrix.length; i++) {
//             for(int j = 0; j < matrix.length; j++) {
//                 System.out.print(matrix[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
// }