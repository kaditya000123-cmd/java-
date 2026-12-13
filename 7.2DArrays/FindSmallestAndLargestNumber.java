// public class FindSmallestAndLargestNumber{
//     public static void printspiral(int matrix[][]) {
//         int startRow=0;
//         int startColumn=0;
//         int endRow=matrix.length-1;
//         int endcolumn=matrix[0].length-1;

//         while(startRow<=endRow && startColumn<=endcolumn) {
//             //top
//             for(int j=startColumn;j<=endcolumn;j++) {
//                 System.out.print(matrix[startRow][j]+" ");
//             }
//             //right
//             for(int i=startRow+1;i<=endRow;i++) {
//                 System.out.print(matrix[i][endcolumn]+" ");
//             }
//             // bottom
//             for(int j=endcolumn-1;j>=startColumn;j--) {
//                 if(startRow==endRow) {
//                     break;
//                 }
//                 System.out.print(matrix[endRow][j]+" ");
//             }
//             //left
//             for(int i=endRow-1;i>=startRow+1;i--) {
//                 if(startColumn==endcolumn) {
//                     break;
//                 }
//                 System.out.print(matrix[i][startColumn]+" ");
//             }
//             startColumn++;
//             startColumn++;
//             endRow--;
//             endcolumn--;
//         }
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         int matrix[][]={
//             {1,2,3,4},
//             {5,6,7,8},
//             {9,10,11,12},
//             {13,4,15,16},
//     };
//     printspiral(matrix);
//     }
// }