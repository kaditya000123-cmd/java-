

// import java.util.Stack;

// public class DuplicateParentheses {

//     public static boolean isDuplicate(String str) {
//         Stack<Character> s = new Stack<>();

//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);

//             // Closing bracket
//             if (ch == ')') {
//                 int count = 0;

//                 while (s.peek() != '(') {
//                     s.pop();
//                     count++;
//                 }

//                 if (count < 1) {
//                     return true;
//                 } else {
//                     s.pop(); // remove '('
//                 }

//             } else {
//                 s.push(ch);
//             }
//         }

//         return false;
//     }

//     public static void main(String[] args) {
//         String str1 = "((a+b))";
//         String str2 = "(a-b)";
//         String str3 = "((a))";

//         System.out.println(isDuplicate(str1)); // true
//         System.out.println(isDuplicate(str2)); // false
//         System.out.println(isDuplicate(str3)); // true
//     }
// }