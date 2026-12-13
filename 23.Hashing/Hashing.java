//  Hashing 

// map-->> HashMap , LinkedHashMap , TreeMap
// set -->> HashSet,LinkedHashSet , TreeSet



// HashMap
 // (key ,  value)
 /*
 menu 
 tea   50
 samosa  15
 pizza   2560
 buger  50
 coffee 50
 */

 // HashMap operation 
 /*
  put(key,value)
  get(key)
  containsKey(key)
  remove(key)
 */

  // HashMap<String, integer> hm = new hashMap<>();
//   import java.util.*;
//   public class Hashing{
//     public static void main(String[] args) {
//         //create
//         HashMap<String,Integer> hm= new HashMap<>();
//         hm.put("india", 100);
//         hm.put("china", 150);
//         hm.put("us", 50);
//         System.out.println(hm);

//         int population = hm.get("india");
//         System.out.println(population);
//     }
//   }


// //insert - 0(1)
// import java.util.*;
//   public class Hashing{
//     public static void main(String[] args) {
        
//         HashMap<String,Integer> hm= new HashMap<>();
//         hm.put("india", 100);
//         hm.put("china", 150);
//         hm.put("us", 50);
//         System.out.println(hm);
//         System.out.println(hm.get("indonesia"));
//     }
//   }


// // containsKey - 0(1)
// import java.util.*;
//   public class Hashing{
//     public static void main(String[] args) {
//         //create
//         HashMap<String,Integer> hm= new HashMap<>();
//         hm.put("india", 100);
//         hm.put("china", 150);
//         hm.put("us", 50);
//         System.out.println(hm);

//         System.out.println(hm.containsKey("india"));
//         System.out.println(hm.containsKey("indonesia"));
//     }
//   }



// // remove 
// import java.util.*;
//   public class Hashing{
//     public static void main(String[] args) {
//         //create
//         HashMap<String,Integer> hm= new HashMap<>();
//         hm.put("india", 100);
//         hm.put("china", 150);
//         hm.put("us", 50);
//         System.out.println(hm);

//         System.out.println(hm.remove("china"));

//         System.out.println(hm);
//     }
//   }


// //size
// import java.util.*;
//   public class Hashing{
//     public static void main(String[] args) {
//         //create
//         HashMap<String,Integer> hm= new HashMap<>();
//         hm.put("india", 100);
//         hm.put("china", 150);
//         hm.put("us", 50);
//         System.out.println(hm);

//         System.out.println(hm.size());
//     }
//   }



// isEmpty
// import java.util.*;
//   public class Hashing{
//     public static void main(String[] args) {
//         //create
//         HashMap<String,Integer> hm= new HashMap<>();
//         hm.put("india", 100);
//         hm.put("china", 150);
//         hm.put("us", 50);
//         System.out.println(hm);
//         System.out.println(hm.isEmpty());
//     }
// }



// clear
import java.util.*;
  public class Hashing{
    public static void main(String[] args) {
        //create
        HashMap<String,Integer> hm= new HashMap<>();
        hm.put("india", 100);
        hm.put("china", 150);
        hm.put("us", 50);
        System.out.println(hm);
        hm.clear();
        System.out.println(hm.isEmpty());
    }
}