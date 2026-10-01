//         *
//       * * 
//     * * *
//   * * * *
// * * * * *

// public class InvertedRotatedHalfPyramidPattern{
//     public static void invertedrotatedhalfpyramidpattern(int n) {
//         // outer loop
//         for(int i = 1; i <= n; i++) {
//             // spaces
//             for(int j = 1; j <= n-i; j++) {
//                 System.out.print(" ");
//             }
//             // stars
//             for(int j = 1; j <= i; j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// public static void main(String[] args) {
//     invertedrotatedhalfpyramidpattern(5);
// }
// }




public class InvertedRotatedHalfPyramidPattern{
    public static void main(String[] args) {
        int n=5;
        for(int row = 1; row <= n; row++) {
            for(int column = 1; column <= n; column++ ) {
                if( row+column >= n+1) {
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
    }
}