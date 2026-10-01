//for column
// public class SpiralMatrix{
//     public static void printspiral(int matrix[][]) {
//         int x=2;
//         int col=x;
//         for(int row=0;row<matrix.length;row++) {
//             System.out.println(matrix[row][col]);
//         }
//     }
//     public static void main(String[] args) {
//         int matrix[][]= {{1,6,11,14,21},
//                          {2,7,12,15,25},
//                          {3,8,13,16,22},
//                          {4,9,17,19,24},
//                          {5,10,25,18,33}};
//                          printspiral(matrix);
//     }
// }  ans =11,12,13,17,25


// public class SpiralMatrix{
//     public static void printspiral(int matrix[][]) {
//         int x=2;
//         int col=x;
//         for(int row = matrix.length - 1; row >= 0; row--) {
//             System.out.println(matrix[row][col]);
//         }
//     }
//     public static void main(String[] args) {
//         int matrix[][]= {{1,6,11,14,21},
//                          {2,7,12,15,25},
//                          {3,8,13,16,22},
//                          {4,9,17,19,24},
//                          {5,10,25,18,33}};
//                          printspiral(matrix);
//     }
// } ans= 25,17,13,12,11


//for row

// public class SpiralMatrix{
//     public static void printspiral( int matrix[][]) {
//          int y=2;
//          int row=y;
//          for(int col=0;col<matrix[0].length;col++) {
//             System.out.println(matrix[row][col]);

//          }
//     }
//     public static void main(String[] args) {
//         int matrix[][]= {{1,6,11,14,21},
//                          {2,7,12,15,25},
//                          {3,8,13,16,22},
//                          {4,9,17,19,24},
//                          {5,10,25,18,33}};
//                          printspiral(matrix);
        
//     }
// } ans=3,8,13,16,22


// public class SpiralMatrix{
//      public static void printspiral( int matrix[][]) {
//         int y=2;
//         int row=y;
//         for(int col=matrix[0].length-1;col>=0;col--) {
//             System.out.println(matrix[row][col]);
//         }
//      }
//     public static void main(String[] args) {
//         int matrix[][]= {{1,6,11,14,21},
//                          {2,7,12,15,25},
//                          {3,8,13,16,22},
//                          {4,9,17,19,24},
//                          {5,10,25,18,33}};
//                          printspiral(matrix);
//     }
// }
//  ans=22,16,13,8 ,3


//spiralmatrix=1,2,3,4,5,10,20,18,33,24,22,25,21,14,6,7,8,9,17,19,16,15,12,13

public class SpiralMatrix{
    public static void printspiral(int matrix[][]) {
        int n=matrix.length;
        int m=matrix[0].length;
        int startrow=0,startcolumn=0,endrow=n-1,endcolum =m-1;
        int row,col;
        while(startrow<=endrow && startcolumn<=endcolum) {
            //print starting col from sr to er
            col=startcolumn;
            for(row=startrow;row<=endrow;row++) {
                System.out.print(matrix[row][col]+", ");
            }
            startcolumn++;
            //print ending row from sc to ec
            row =endrow;
            for(col=startcolumn;col<=endcolum && startcolumn<=endcolum;col++) {
                System.out.print(matrix[row][col] +" ,");
            }
            endrow--;
            //print ending col from er to sr
            col=endcolum;
            for(row=endrow;row>=startrow && startcolumn <=endrow && startcolumn<=endcolum;row--) {
                System.out.print(matrix[row][col]+", ");
            }endcolum--;
            //print starting row from ec to sc
            row=startrow;
            for(col=endcolum;col>=startcolumn && startcolumn<=endrow&&startcolumn<=endcolum;col--) {
                System.out.print(matrix[row][col] + ",");
            }
            startrow++;
        }
    }
    public static void main(String[] args) {
         int matrix[][]= {{1,6,11,14,21},
                         {2,7,12,15,25},
                         {3,8,13,16,22},
                         {4,9,17,19,24},
                         {5,10,25,18,33}};
                         printspiral(matrix);
    }
}