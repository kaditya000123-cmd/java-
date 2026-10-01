// import java.util.ArrayList;

// public class PairSum1 {
//     public static Boolean pairsum(ArrayList<Integer>List, int target) {
//         int lp =0 ; 
//         int rp = List.size()-1;
        
//         while(lp != rp) {
//             // case 1
//             if(List.get(lp)+List.get(rp)== target) {
//                 return true;
//             }
//             // case 2 
//             if(List.get(lp)+List.get(rp) < target) {
//                 lp++;
//             }else{
//                 // case 3 
//                 rp--;
//             }
//         }
//         return false;
//     }
//     public static void main(String[] args) {
//         ArrayList<Integer>List=new ArrayList<>();
//         List.add(1);
//         List.add(2);
//         List.add(3);
//         List.add(4);
//         List.add(5);
//         List.add(6);

//         int target=9;
//         System.out.println(pairsum(List, target));
//     }
// }
