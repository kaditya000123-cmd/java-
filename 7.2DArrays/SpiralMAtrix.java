// // 1.print column of a matrix from top to down
// public class SpiralMAtrix{
//     public static void printspiral(int [][]matrix) {
//         int x=2;
//         int column=x;
//         for(int row=0;row<matrix.length;row++) {
//             System.out.println(matrix[row][column]);
//         }
//     }
//     public static void main(String[] args) {
//         int matrix[][]={
//             {1,6,11,14,21},
//             {2,7,12,15,25},
//             {3,8,13,16,22},
//             {4,9,17,19,24},
//             {5,10,20,18,33},
//         };
//         printspiral(matrix);
//     }
// }




// // 2. print column of a matrix from bottom to top
// public class SpiralMAtrix{
//     public static void printspiral(int [][]matrix) {
//         int x=2;
//         int column=x;
//         for(int row = matrix.length - 1; row >= 0; row--) {
//          System.out.println(matrix[row][column]);

//         }
//     }
//     public static void main(String[] args) {
//         int matrix[][]={
//             {1,6,11,14,21},
//             {2,7,12,15,25},
//             {3,8,13,16,22},
//             {4,9,17,19,24},
//             {5,10,20,18,33},
//         };
//         printspiral(matrix);
//     }
// }




//  //3.find row of a matrix from left to right
// public class SpiralMAtrix{
//     public static void printspiral(int [][]matrix) {
//         int y=3;
//         int row=y;
//         for(int col=0;col<matrix.length;col++) {
//             System.out.println(matrix[row][col]);
//         }
//     }
//     public static void main(String[] args) {
//         int matrix[][]={
//             {1,6,11,14,21},
//             {2,7,12,15,25},
//             {3,8,13,16,22},
//             {4,9,17,19,24},
//             {5,10,20,18,33},
//         };
//         printspiral(matrix);
//     }
// }








//  4.find row of a matrix from right to left
// public class SpiralMAtrix{
//     public static void printspiral(int [][]matrix) {
//         int y=3;
//         int row=y;
//         for(int col=matrix.length-1;col>0;col--) {
//             System.out.println(matrix[row][col]);
//         }
//     }
//     public static void main(String[] args) {
//         int matrix[][]={
//             {1,6,11,14,21},
//             {2,7,12,15,25},
//             {3,8,13,16,22},
//             {4,9,17,19,24},
//             {5,10,20,18,33},
//         };
//         printspiral(matrix);
//     }
// }


// // 5. print spiralmatrix
// public class  SpiralMAtrix{
//     public static void printSpiral(int[][] matrix) {
//         int startRow = 0;
//         int endRow = matrix.length - 1;
//         int startCol = 0;
//         int endCol = matrix[0].length - 1;

//         while (startRow <= endRow && startCol <= endCol) {

//             // Top row
//             for (int j = startCol; j <= endCol; j++) {
//                 System.out.print(matrix[startRow][j] + " ");
//             }

//             // Right column
//             for (int i = startRow + 1; i <= endRow; i++) {
//                 System.out.print(matrix[i][endCol] + " ");
//             }

//             // Bottom row
//             if (startRow < endRow) {
//                 for (int j = endCol - 1; j >= startCol; j--) {
//                     System.out.print(matrix[endRow][j] + " ");
//                 }
//             }

//             // Left column
//             if (startCol < endCol) {
//                 for (int i = endRow - 1; i > startRow; i--) {
//                     System.out.print(matrix[i][startCol] + " ");
//                 }
//             }

//             startRow++;
//             endRow--;
//             startCol++;
//             endCol--;
//         }
//     }

//     public static void main(String[] args) {
//         int matrix[][] = {
//             {1, 6, 11, 14, 21},
//             {2, 7, 12, 15, 25},
//             {3, 8, 13, 16, 22},
//             {4, 9, 17, 19, 24},
//             {5, 10, 20, 18, 33},
//         };

//         printSpiral(matrix);
//     }
// }



 
 