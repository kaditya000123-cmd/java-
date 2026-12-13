// *
// * *
// * * *
// * * * *
// * * * * *
// public class StarPattern{
//     public static void main(String[] args) {
//         for(int line=1;line<=4;line++) {
//             for(int star=1;star<=line;star++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }


public class StarPattern{
    public static void main(String[] args) {
        int n=4;
        for(int row=1;row<=n;row++) {
            for(int column=1;column<=n;column++) {
                if(row-column>=0) {
                    System.out.print("*"+" ");
                }
            }
            System.out.println();
        }
    }
}