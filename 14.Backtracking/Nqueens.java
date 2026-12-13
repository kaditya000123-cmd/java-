// public class Nqueens {

    // public static boolean issafe(char board[][], int row, int column) {

    //     // vertical up
    //     for (int i = row - 1; i >= 0; i--) {
    //         if (board[i][column] == 'q') {
    //             return false;
    //         }
    //     }

    //     // diagonal left up
    //     for (int i = row - 1, j = column - 1; i >= 0 && j >= 0; i--, j--) {
    //         if (board[i][j] == 'q') {
    //             return false;
    //         }
    //     }

    //     // diagonal right up
    //     for (int i = row - 1, j = column + 1; i >= 0 && j < board.length; i--, j++) {
    //         if (board[i][j] == 'q') {
    //             return false;
    //         }
    //     }

    //     return true;
    // }

    // public static void nqueens(char board[][], int row) {

    //     // base case
    //     if (row == board.length) {
    //         Printboard(board);
    //         return;
    //     }

    //     for (int j = 0; j < board.length; j++) {
    //         if (issafe(board, row, j)) {
    //             board[row][j] = 'q';     // place queen
    //             nqueens(board, row + 1); // recursion
    //             board[row][j] = 'x';     // backtracking
    //         }
    //     }
    // }

    // public static void Printboard(char board[][]) {
    //     System.out.println("--------chessboard--------");
    //     for (int i = 0; i < board.length; i++) {
    //         for (int j = 0; j < board.length; j++) {
    //             System.out.print(board[i][j] + " ");
    //         }
    //         System.out.println();
    //     }
    // }

//     public static void main(String[] args) {
//         int n = 4;
//         char board[][] = new char[n][n];

//         // initialize board
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < n; j++) {
//                 board[i][j] = 'x';
//             }
//         }

//         nqueens(board, 0);
//     }
// }




// //2.

// public class Nqueens {

//     public static boolean issafe(char board[][], int row, int column) {

//         // vertical up
//         for (int i = row - 1; i >= 0; i--) {
//             if (board[i][column] == 'q') {
//                 return false;
//             }
//         }

//         // diagonal left up
//         for (int i = row - 1, j = column - 1; i >= 0 && j >= 0; i--, j--) {
//             if (board[i][j] == 'q') {
//                 return false;
//             }
//         }

//         // diagonal right up
//         for (int i = row - 1, j = column + 1; i >= 0 && j < board.length; i--, j++) {
//             if (board[i][j] == 'q') {
//                 return false;
//             }
//         }

//         return true;
//     }

//     public static void nqueens(char board[][], int row) {

//         // base case
//         if (row == board.length) {
//            // Printboard(board);
//            count++;
//             return;
//         }

//         for (int j = 0; j < board.length; j++) {
//             if (issafe(board, row, j)) {
//                 board[row][j] = 'q';     // place queen
//                 nqueens(board, row + 1); // recursion
//                 board[row][j] = 'x';     // backtracking
//             }
//         }
//     }

//     public static void Printboard(char board[][]) {
//         System.out.println("--------chessboard--------");
//         for (int i = 0; i < board.length; i++) {
//             for (int j = 0; j < board.length; j++) {
//                 System.out.print(board[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
//  static int count = 0;

// public static void main(String[] args) {
//     int n = 4;
//     char board[][] = new char[n][n];

//     // initialize board
//     for (int i = 0; i < n; i++) {
//         for (int j = 0; j < n; j++) {
//             board[i][j] = 'x';
//         }
//     }

//     nqueens(board, 0);

//     System.out.println("total ways to solve = " + count);
// }
// }




// //3.

// public class Nqueens {

//     public static boolean issafe(char board[][], int row, int column) {

//         // vertical up
//         for (int i = row - 1; i >= 0; i--) {
//             if (board[i][column] == 'q') {
//                 return false;
//             }
//         }

//         // diagonal left up
//         for (int i = row - 1, j = column - 1; i >= 0 && j >= 0; i--, j--) {
//             if (board[i][j] == 'q') {
//                 return false;
//             }
//         }

//         // diagonal right up
//         for (int i = row - 1, j = column + 1; i >= 0 && j < board.length; i--, j++) {
//             if (board[i][j] == 'q') {
//                 return false;
//             }
//         }

//         return true;
//     }
// public static boolean nqueens(char board[][], int row) {

//     // base case
//     if (row == board.length) {
//         return true; // solution found
//     }

//     for (int j = 0; j < board.length; j++) {
//         if (issafe(board, row, j)) {
//             board[row][j] = 'q'; // place queen

//             if (nqueens(board, row + 1)) {
//                 return true; // stop when first solution found
//             }

//             board[row][j] = 'x'; // backtrack
//         }
//     }

//     return false; // no valid position in this row
// }
//     public static void Printboard(char board[][]) {
//         System.out.println("--------chessboard--------");
//         for (int i = 0; i < board.length; i++) {
//             for (int j = 0; j < board.length; j++) {
//                 System.out.print(board[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
//  static int count = 0;
// public static void main(String[] args) {
//     int n = 4;
//     char board[][] = new char[n][n];

//     // initialize board
//     for (int i = 0; i < n; i++) {
//         for (int j = 0; j < n; j++) {
//             board[i][j] = 'x';
//         }
//     }

//     if (nqueens(board, 0)) {
//         System.out.println("solution is possible");
//         Printboard(board);
//     } else {
//         System.out.println("solution is not possible");
//     }
// }
// }

