
// public class MaxSubArraySum {
//     public static void maxsubarraysum(int numbers[]) {
//         int currsum = 0;
//         int maxsum = Integer.MIN_VALUE;
//         for (int i = 0; i < numbers.length; i++) {
//             int start = i;
//             for (int j = i; j < numbers.length; j++) {
//                 int end = j;
//                 currsum = 0;
//                 for (int k = start; k <= end; k++) {
//                     currsum += numbers[k];
//                 }
//                 System.out.println(currsum);
//                 if (maxsum < currsum) {
//                     maxsum = currsum;
//                 }
//             }
//         }
//         System.out.println("Maximum Subarray Sum = " + maxsum);
//     }
//     public static void main(String[] args) {
//         int numbers[] = {2, 4, 6, 8, 10};
//         maxsubarraysum(numbers);
//     }
// }




// ///// prefix sum
// public class MaxSubArraySum{
//     public static void maxsubarraysum(int numbers[]) {
//         int currsum=0;
//         int maxsum=Integer.MIN_VALUE;
//         int prefix[] = new int[numbers.length];
//         prefix[0]=numbers[0];
//         for(int i=1;i<prefix.length;i++) {
//             prefix[i]=prefix[i-1]+numbers[i];
//         }
//         for(int i=0;i<numbers.length;i++) {
//             int start=i;
//             for(int j=i;j<numbers.length;j++) {
//                 int end=j;
//                 currsum=start==0 ? prefix[end] : prefix[end]-prefix[start-1];
//                 if(maxsum<currsum) {
//                     maxsum=currsum;
//                 }
//             }
//         }

//         System.out.println("max sum="+ maxsum);
//     }
//     public static void main(String[] args) {
//         int numbers[]={1,-2,6,-1,3};
//         maxsubarraysum(numbers);
//     }
// }




// // // kadanes algoriths
// public class MaxSubArraySum{
//     public static void kadanes(int numbers[]) {
//         int maxsum=Integer.MIN_VALUE;
//         int currentsum=0;

//         for(int i=0;i<numbers.length;i++) {
//             currentsum=currentsum+numbers[i];
//             if(currentsum<0) {
//                 currentsum=0;
//             }
//             maxsum=Math.max(currentsum, maxsum);
//         }
//         System.out.println("our maxsubarray sum is:"+maxsum);
//     }
//     public static void main(String[] args) {
//         int numbers[]={-2,-3,4,-1,-2,1,5,-3};
//         kadanes(numbers);
//     }
// }
