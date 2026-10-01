// import java.util.ArrayList;
// public class MultiDimensionalArrayList {
//     public static void main(String[] args) {
//         ArrayList<ArrayList<Integer>> MainList=new ArrayList<>();
//         ArrayList<Integer> List=new ArrayList<>();
//         List.add(1); List.add(2);
//         MainList.add(List);
//         ArrayList<Integer>List2 = new ArrayList<>();
//         List2.add(3); List2.add(4);
//         MainList.add(List2);
//         for( int i = 0 ; i < MainList.size() ; i++) {
//             ArrayList<Integer>currList=MainList.get(i);
//             for(int j = 0 ; j < currList.size(); j++) {
//                 System.out.print( currList.get(j)+" ");
//             }
//             System.out.println();
//         }

//     }
    
// }





// import java.util.ArrayList;
// public class MultiDimensionalArrayList {
//     public static void main(String[] args) {
//         ArrayList<ArrayList<Integer>> MainList=new ArrayList<>();
//         ArrayList<Integer> List=new ArrayList<>();
//         List.add(1); List.add(2);
//         MainList.add(List);
//         ArrayList<Integer>List2 = new ArrayList<>();
//         List2.add(3); List2.add(4);
//         MainList.add(List2);
//         for( int i = 0 ; i < MainList.size() ; i++) {
//             ArrayList<Integer>currList=MainList.get(i);
//             for(int j = 0 ; j < currList.size(); j++) {
//                 System.out.println( currList.get(j)+" ");
//             }
//             System.out.println(MainList);
//         }

//     }
    
// }



// import java.util.ArrayList;

// public class MultiDimensionalArrayList {
//     public static void main(String[] args) {
//         // Initialization
//         ArrayList<ArrayList<Integer>> MainList = new ArrayList<>();
//         ArrayList<Integer> List1 = new ArrayList<>();
//         ArrayList<Integer> List2 = new ArrayList<>();
//         ArrayList<Integer> List3 = new ArrayList<>();

//         // Executable logic (loops) must be inside a method
//         for(int i = 1 ; i <= 5 ; i++) {
//             List1.add(i * 1);
//             List2.add(i * 2);
//             List3.add(i * 3);
//         }

//         // Adding sublists to the main list
//         MainList.add(List1);
//         MainList.add(List2);
//         MainList.add(List3);

//         // Case-sensitive fix: MainList (not mainList)
//         System.out.println(MainList);
//     }
// }




// import java.util.ArrayList;

// public class MultiDimensionalArrayList {
//     public static void main(String[] args) {
//         // Initialization
//         ArrayList<ArrayList<Integer>> MainList = new ArrayList<>();
//         ArrayList<Integer> List1 = new ArrayList<>();
//         ArrayList<Integer> List2 = new ArrayList<>();
//         ArrayList<Integer> List3 = new ArrayList<>();

//         // Executable logic (loops) must be inside a method
//         for(int i = 1 ; i <= 5 ; i++) {
//             List1.add(i * 1);
//             List2.add(i * 2);
//             List3.add(i * 3);
//         }

//         // Adding sublists to the main list
//         MainList.add(List1);
//         MainList.add(List2);
//         MainList.add(List3);

//         // Case-sensitive fix: MainList (not mainList)
//         System.out.println(MainList);

//         for(int i = 0 ; i < MainList.size(); i++) {
//             ArrayList<Integer>currList = MainList.get(i);
//             for(int j= 0 ; j < currList.size(); j++) {
//                 System.out.print(currList.get(j)+ " ");
//             }
//         }
//         System.out.println();
//     }
// }
