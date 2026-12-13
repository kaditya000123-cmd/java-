// Symbol that tell compiler to perform some operation

// example    sum=a+b    a&b are called operands  and + are called operator expression

// Types of operators 
// arithmetic operators(binary/ unary)
// relational operators
// logical operators
// bitwise operators
// assignment operators


//         Arithmetic operators 
//         binary                  unary
//           +                         ++                       a=a+1   ++ increment
//           -                         --                       a=a-1   -- decrement
//           *
//           /                                                 pre increment         post increment
//           %                                                  ++ a                  a++
//                                                              --a                   a--
//                                                              1. value chnage          1.value use
//                                                              2. value use             2. value change

 
// ++a

// public class  basic{
//     public static void main(String[] args) {
//         int a=10;
//         int b=++a;
//         System.out.println(a);
//         System.out.println(b);
//     }
// }    //Ans 11, 11

//         a++

// public class  basic{
//     public static void main(String[] args) {
//         int a=10;
//         int b=a++;
//         System.out.println(a);
//         System.out.println(b);
//     }
// }    //Ans 11,10

 //          --a

// public class  basic{
//     public static void main(String[] args) {
//         int a=10;
//         int b=--a;
//         System.out.println(a);
//         System.out.println(b);
//     }
// }    //Ans 9,9


//            a--
// public class  basic{
//     public static void main(String[] args) {
//         int a=10;
//         int b=a++;
//         System.out.println(a);
//         System.out.println(b);
//     }
// }    //Ans 11,10


//          relational operators

//               ==      (equal to)
//               !=      (not equal to)
//               >       (smaller to)
//               <       (greater to)
//               >=      (smaller and equal to)  
//               <=      (greater and equal to)

//example
// public class basic{
//     public static void main(String[] args) {
//         int A=10;
//         int B=5;
//         System.out.println(A==B);
//         System.out.println(A!=B);
//         System.out.println(A>B);
//         System.out.println(A>=B);
//         System.out.println(A<B);
//         System.out.println(A<=B);
//     }
// }




//                     logical operators 

//          &&(logical AND)
//          ||(logical NOR)
//          !(logical NOT)

//                                      &&(logical AND)
//               Statement 1        Statement 2                 Answer
//               True               True                        True
//               True               False                       False       ((3<2)&&(5>0))
//               False              True                        False       ((3>2)&&(5>0))
//               False              False                       False


//                                      ||(logical NOR)
//               Statement 1        Statement 2                 Answer
//               True               True                        True
//               True               False                       True          ((3<2)||(5>0))
//               False              True                        True          ((3>2)||(5>0))
//               False              False                       False


//                                      !(logical NOT)
//               Statement 1                         Answer
//               True                                False             (!(3>2))
 //              False                               True              (1(0>5))




 //                      Assignment operators
 //            =      
 //            +=
 //            -=                      A=A+10             B=B-5
 //            *=                      A+=10              B-=5
 //            /=






 // public class  Add{
//     public static void main(String[] args) {
//         int A=10;
//         int B=5;
//         System.out.println("Add= "+(A+B));
//     }
// }
  



//  public class basic{
//     public static void main(String[] args) {
//         int A=10;
//         A=A+10;
//         System.out.println(A);
//     }
//  }    //Answer  20


//  public class basic{
//     public static void main(String[] args) {
//         int A=10;
//         A+=10;
//         System.out.println(A);
//     }
//  }    //Answer  20



//   public class basic{
//      public static void main(String[] args) {
//          int B=10;
//          B=B-5;
//          System.out.println(B);
//      }
//  }    //Answer  5


// public class basic{
//      public static void main(String[] args) {
//          int B=10;
//          B-=5;;
//          System.out.println(B);
//      }
//  }    //Answer  5



// public class basic{
//      public static void main(String[] args) {
//          int B=10;
//          B=B*5;
//          System.out.println(B);
//      }
//  }    //Answer  50



// public class basic{
//      public static void main(String[] args) {
//          int B=10;
//          B*=5;
//          System.out.println(B);
//      }
//  }    //Answer  50




// public class basic{
//      public static void main(String[] args) {
//          int B=10;
//          B=B/5;
//          System.out.println(B);
//      }
//  }    //Answer  2



// public class basic{
//      public static void main(String[] args) {
//          int B=10;
//          B/=5;
//          System.out.println(B);
//      }
//  }    //Answer  2



// public class basic{
//      public static void main(String[] args) {
//          int B=10;
//          B=B%5;
//          System.out.println(B);
//      }
//  }    //Answer  0




// public class basic{
//      public static void main(String[] args) {
//          int B=10;
//          B%=5;
//          System.out.println(B);
//      }
//  }    //Answer  0



//                            operaor precedence
//operator precedence determines the order in which the operators in an expression are evaluated
// for example -    int x=3*4-1
/*in the above example the value of x will be 11 not 9.)
  this happens because the precedence of * operator is hogher than - operator 
 that is why the expression is evaluated (3*4)-1 not 3*(4-1) */


 //                                                 operator precedence table
 //  operators                                 precedence                             associativity                
 //  postifix increment and decrement                 ++,--                                  left to right
 //  prefix increment and decrement and unary         ++,--,+,-,~,!                          left to right
 //  multiplicative                                   *,/,%                                  left to right
 //  additive                                         +,-                                    left to right
 //  shift                                            <<,>>,>>>                              left to right
 //  relational                                       <,>,<=,>=,instance of                  left to right
 //  equality                                         ==,!=                                  left to right
 //  bitwise AND                                      &                                      left to right
 //  bitwise exclusive OR                             ^                                      left to right
 //  bitwise inclusive OR                             |                                      left to right
 //  logical AND                                      &&                                     left to right
 //  logical OR                                       ||                                     left to right
 //  ternary                                          ?                                      right to left
 //  assignment                                       =,+=,=,*=,/=,%=,&=,^=,|=               right to left
 //                                                 <<=,>>=,>>>=                             right to left


// public class basic{
//     public static void main(String[] args) {
//         int x=2,y=5;
//         int exp1=(x*y/x);
//         int exp2=(x*(y/x));
//         System.out.println(exp1 + " ");
//          System.out.println(exp2 + " ");
//     }
//  }  //  Answer is 5,4



// public class basic{
//     public static void main(String[] args) {
//         int x=200,y=50,z=100;
//         if(x>y && y>z) {
//             System.out.println("hello");
//         }
//         if(z>y && z<x) {
//             System.out.println("java");
//         }
//         if((y+200)<x && (y+150) <z) {
//             System.out.println("hello java");
//         }
//     }
// }   //output is java


// public class basic{
//     public static void main(String[] args) {
//         int x,y,z;
//         x=y=z=2;
//         x+=y;
//         y-=z;
//         z/=(x+y);
//         System.out.println( x+" "+y+" "+z);
//     }
// } // output is 4,0,0


// public class basic{
//     public static void main(String[] args) {
//         int x=9,y=12;
//         int a=2,b=4,c=6;
//         int exp=4/3*(x+34)+9*(a+b*c)+(3+y*(2+9)/(a+b*y));
//         System.out.println(exp);
//     }
// } //output is 282



// public class basic{
//     public static void main(String[] args) {
//         int x=10,y=5;
//         int exp1=(y*(x/y+x/y));
//         int exp2=(y*x/y+y*x/y);
//         System.out.println(exp1);
//         System.out.println(exp2);
//     }
// }  //output is 20,20





