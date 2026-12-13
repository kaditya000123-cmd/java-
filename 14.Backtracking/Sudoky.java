// public class Sudoky {

//     public static boolean issafe(int sudoky[][], int row, int column, int digit) {

//         // column
//         for (int i = 0; i < 9; i++) {
//             if (sudoky[i][column] == digit) {
//                 return false;
//             }
//         }

//         // row
//         for (int j = 0; j < 9; j++) {
//             if (sudoky[row][j] == digit) {
//                 return false;
//             }
//         }


//         return true;
//     }

//     public static boolean sudokysolver(int sudoky[][], int row, int column) {
//         // base case
//         if (row == 9 && column==9) {
//             return true;
//         }else if(row==9) {
//             return false;
//         }
//         // next cell
//         int nextRow = row;
//         int nextColumn = column + 1;

//         if (column + 1 == 9) {
//             nextRow = row + 1;
//             nextColumn = 0;
//         }

//         // skip filled cells
//         if (sudoky[row][column] != 0) {
//             return sudokysolver(sudoky, nextRow, nextColumn);
//         }

//         // try digits
//         for (int digit = 1; digit <= 9; digit++) {
//             if (issafe(sudoky, row, column, digit)) {
//                 sudoky[row][column] = digit;

//                 if (sudokysolver(sudoky, nextRow, nextColumn)) {
//                     return true;
//                 }

//                 sudoky[row][column] = 0; // backtrack
//             }
//         }
//         return false;
//     }
//     public static void printsudoky(int sudoky[][]) {
//         for (int i = 0; i < 9; i++) {
//             for (int j = 0; j < 9; j++) {
//                 System.out.print(sudoky[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }

//     public static void main(String[] args) {
//         int sudoky[][] = {
//             {0,0,8,0,0,0,0,0,0},
//             {4,9,0,1,5,7,0,0,2},
//             {0,0,3,0,0,4,1,9,0},
//             {1,8,5,0,6,0,0,2,0},
//             {0,0,0,0,2,0,0,6,0},
//             {9,6,0,4,0,5,3,0,0},
//             {0,3,0,0,7,2,0,0,4},
//             {0,4,9,0,3,0,0,5,7},
//             {8,2,7,0,0,9,0,1,3},
            
//         };

//         if (sudokysolver(sudoky, 0, 0)) {
//             System.out.println("solution exists");
//             printsudoky(sudoky);
//         } else {
//             System.out.println("solution does not exist");
//         }
//     }
// }