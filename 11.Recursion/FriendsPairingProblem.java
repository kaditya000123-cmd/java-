// // given n friends, each one can remain single or can be paired up with some other friend
// // each friend cab be paired only once. find out the total number of ways in which friends can
// // remain single or can be paired up.


// public class FriendsPairingProblem{
//     public static int friendspairingproblem(int n) {
//         if(n == 1 || n == 2) {
//             return n;
//         }
//         // choice
//         // single
//         int fnm1 = friendspairingproblem(n-1);
//         // pair
//         int fnm2 = friendspairingproblem(n-2);
//         // totalways
//         int totalways= fnm1+fnm2;
//         return friendspairingproblem(n-1)+(n-1)* friendspairingproblem(n-2);
//        // return totalways;
//     }
//     public static void main(String[] args) {
//         System.out.println (friendspairingproblem(3));
//     }
// }