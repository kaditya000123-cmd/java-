//                                                     Acess modifiers
//     Acess modifiers    within class    within package      outside package by subclass only       outside package
//     private            y               n                   n                                      n
//     default            y               y                   n                                      n
//     protected          y               y                   y                                      n
//     public             y               y                   y                                      y





// public class Access_modifiers{
//     public static void main(String[] args) {
//         BankAccount MyAcc= new BankAccount();
//         MyAcc.USername="Aditya";
//         MyAcc.Password="ABCD";
//     }
// }
// class BankAccount{
//     public String USername;
//     private String Password;
// }
// //this will not work the code will not give answer because it is private to show that we use another code which is given


// public class Access_Modifiers {
//     public static void main(String[] args) {
//         BankAccount MyAcc = new BankAccount();
//         MyAcc.Username = "Aditya";
//         MyAcc.setPassword("ABCD");
//     }
// }

// class BankAccount {
//     public String Username;
//     private String Password;

//     // Setter method for Password
//     public void setPassword(String pwd) {
//         Password = pwd;
//     }
// }