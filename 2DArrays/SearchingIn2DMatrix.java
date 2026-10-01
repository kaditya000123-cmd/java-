// public class SeachingIn2DMatrix {

//     public static boolean SeachingIn2DMatrix(int[][] matrix, int target) {
//         int rows = matrix.length, columns = matrix[0].length;

//         for (int r = 0; r < rows; r++) {
//             for (int c = 0; c < columns; c++) {
//                 if (matrix[r][c] == target) {
//                     return true;   // ✅ found
//                 }
//             }
//         }
//         return false;  // ✅ not found
//     }

//     public static void main(String[] args) {
//         int matrix[][] = {
//             {10, 12, 15, 18, 23},
//             {25, 28, 32, 35, 38},
//             {41, 45, 46, 49, 52},
//             {53, 55, 58, 60, 62}
//         };

//         System.out.println(SeachingIn2DMatrix(matrix, 45));
//     }
// }




// public class SearchingIn2DMatrix{
//     public static boolean searchmatrix(int [][] matrix,int target) {
//         for(int r=0;r<matrix.length;r++) {
//             int left=0,right=matrix[0].length-1;
//             while(left<=right) {
//                 int mid=(left+right)/2;
//                 if(matrix[r][mid]==target)
//                     return true;
//                 if(matrix[r][mid]<target) {
//                     left=mid+1;
//                 }else{
//                     right =mid+1;
//                 }
//             }
//         }
//         return false;
//     }
//     public static void main(String[] args) {
//                 int matrix[][] = {
//             {10, 12, 15, 18, 23},
//             {25, 28, 32, 35, 38},
//             {41, 45, 46, 49, 52},
//             {53, 55, 58, 60, 62}
//         };
//         System.out.println(searchmatrix(matrix, 46));

//     }
// }