/*
Conversion happens when.
a. Type compatible
b. Destination Type > Source Type

byte -> short -> int -> float -> long -> double.
*/



// public  class TypeConversion {
//     public static void main(String[] args) {
//         int a=25;
//         long b=a;
//     //    long a=25;
//     //     int b=a;
//         System.out.println(b);
//     }
// }




// // Type Casting   

// public class TypeConversion{
//     public static void main(String[] args) {
//         float a=25.12f;
//         int b=a;
//     }
// }      //error in answer 



// public class TypeConversion{
//     public static void main(String[] args) {
//         float a=25.12f;
//         int b=(int)a;
// System.out.println(b);
//     }
// }    //  error not in answer 




// public class TypeConversion{
//     public static void main(String[] args) {
//         char ch='a';
//         char ch2='b';
//         int number =ch;
//         int number2=ch2;
//         System.out.println(number);
//         System.out.println(number2);
//     }
// }




/* 
Type promotion in expression
1. java automatically promotes each byte, short, or char operand to int  when evaluating an expression.
2. if one operand is long,float or double the whole expression is promoted to long , float or double respectively.
 
example a+b*c/e  
a=int  b=float  c=char  e=long
*/



// public class TypeConversion{
//     public static void main(String[] args) {
//         char a='a';
//         char b='b';
//         System.out.println((int) (b));
//         System.out.println((int)(a));
//         System.out.println(a);
//         System.out.println(b-a);
//     }
    
// }   
// ans= 98,97,a,1 