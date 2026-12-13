
// * * * * 
// *     *
// *     *
// *     *
// * * * *

// public class HellowRectanglePattern {

//     public static void hellorectangle(int totcols, int totrow) {
//         for(int i = 1; i <= totrow; i++) {
//             for(int j = 1; j <= totcols; j++) {

//                 if(i == 1 || i == totrow || j == 1 || j == totcols) {
//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }
//             System.out.println(); // move to next row
//         }
//     }

//     public static void main(String[] args) {
//         hellorectangle(4, 5);
//     }
// }




public class HellowRectanglePattern{
    public static void main(String[] args) {
        int n=5;
        int val=1;
        for(int row = 1; row <= n; row++) {
            for(int col = 1; col <= n; col++) {
                if(row-col >= 0) {
                    System.out.print(val+" ");
                    val++;
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}