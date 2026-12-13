// /*
// we are given bar of chocalate composed of m*n sequare pieces.one should break the chocolate into single squares .
// each break of a part  of the chocolate is charged a cost expressed by a positive integer . this cost does not depend 
// on the size of the part that is being boolean by a positive integer . this cost does not depend on the size of the part
// that is being broken but only depends on the line the break goes along horizontal lines with y1, y2_____yn-1.
// complete the minimal cost of breaking the whole chocalate into single squares.

// */
// import java.util.*;

// public class chocalaProblem {
//     public static void main(String[] args) {
//         int n=4,  m=6;
//         Integer costver[] = {2,1,3,1,4};// m-1
//         Integer costHor[] = {4,1,2}; // n-1

//         Arrays.sort(costver,Collections.reverseOrder());
//         Arrays.sort(costHor,Collections.reverseOrder());

//         int h = 0, v =0 ;
//         int hp = 0 , vp = 0;
//         int cost = 0 ;

//         while(h < costHor.length && v < costver.length) {
//             if(costver[v] <= costHor[h]) {
//                 cost += (costHor[h]*hp);
//                 vp++;
//                 v++;
//             }
//         }
//         while(v < costver.length) {
//             cost +=(costHor[h]*vp);
//             hp++;
//             v++;
//         }
//          while(h < costHor.length) {
//         cost += (costHor[h]*vp);
//         hp++;
//         vp++;

//     }
//     while(v < costver.length) {
//         cost+= (costver[v] * hp);
//         vp++;
//         v++;
//     }
//     System.out.println("MIN COSTS OF CUTS" + cost);
   
//     }
// }
