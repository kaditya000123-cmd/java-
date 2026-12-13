
// 1. equal funtion



//  public class equalfunction{
//     public static void main(String[] args) {
//         String str="aditya ";
//         String str1="aditya kumar";
//         String str2="aditya";
//         System.out.println(str.equals(str1));
//     }
//  } 





// //2.equal function example
// public class equalfunction {
//     public static void main(String[] args) {
//         String str1 = "Hello";
//         String str2 = "Hello";
//         String str3 = new String("Hello");

//         // Using equals() for content comparison
//         System.out.println(str1.equals(str2)); // true (contents are the same)
//         System.out.println(str1.equals(str3)); // true (contents are the same, even if different objects)

//         // Using == for reference comparison
//         System.out.println(str1 == str2); // true (JVM uses the same object from string pool)
//         System.out.println(str1 == str3); // false (str3 is a new object in a different memory location)
//     }
// }

      

// //1.Same content
// public class equalfunction {
//     public static void main(String[] args) {
//         String s1 = "Hello";
//         String s2 = "Hello";

//         System.out.println(s1.equals(s2));
//     }
// }


// // 2.Different content
// public class equalfunction {
//     public static void main(String[] args) {
//         String s1 = "Hello";
//         String s2 = "World";

//         System.out.println(s1.equals(s2));
//     }
// }



// //3.equalsIgnoreCase()

// public class equalfuncion{
//     public static void main(String[] args) {
//         String s1 = "JAVA";
//         String s2 = "java";

//         System.out.println(s1.equals(s2));           // false
//         System.out.println(s1.equalsIgnoreCase(s2)); // true
//     }
// }
