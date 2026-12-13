// * * * * *
// * * * *
// * * *
// * *
// *

// public class InvertedStarPattern {
//     public static void main(String[] args) {
//         int n = 5;

//         for(int i = 1; i <= n; i++) {
//             for(int star = 1; star <= n - i + 1; star++) {
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }/


public class InvertedStarPattern{
    public static void main(String[] args) {
        int n=5;
        for(int row = 1; row <=n; row++) {
            for(int column = 1; column <= n; column++) {
                if(row+column <= n+1) {
                    System.out.print("*"+" ");
                }else{System.out.print(" ");

                }
            }
             System.out.println();
        }
    }
}