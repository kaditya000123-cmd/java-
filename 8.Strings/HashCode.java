// //1.
// public class HashCode{
//     public static void main(String[] args) {
//         String S="yash";
//         System.out.println(S.hashCode());
//     }
// } // ans-->> 3701597




// //2.
// public class HashCode{
//     public static void main(String[] args) {
//         String S="yash";
//         System.out.println(S.hashCode());
//         S+="D";
//         System.out.println(S.hashCode());
//     }
// }  //ans-->>3701597 -->> 114749575




// //3.
// public class HashCode {
//     public static void main(String[] args) {
//         StringBuffer sf = new StringBuffer("yash");
//         System.out.println(sf.hashCode());
//         sf.append("D");
//         System.out.println(sf.hashCode());
//     }
//  }  //ans-->> 622488023  -->>62248823


//4.
// // do number equal (==) hai uske liye
// public class HashCode{
//     public static void main(String[] args) {
//         String str1=new String("yash");  // String object-->heap memory
//         String str2="yash";  // String literal --> String pool
//         // String 1 heap and str2 is in String pool
//         System.out.println(str1==str2);
//     }
// }  // ans --> false



// //5.
// public class HashCode{
//     public static void main(String[] args) {
//         String str1=new String("yash");  // String object-->heap memory
//         String str2="yash";  // String literal --> String pool
//         str1=str1.intern();  // String heap-->String pool
//         System.out.println(str1==str2);
//     }
// } //  ans-->>true

