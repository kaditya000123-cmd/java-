//                         Base class 
//          Derived class               Derived class 


public class Hierarchical_inheritance{
    public static void main(String[] args) {
        
    }
}
// Base class 
class Animal{
    String color;
    void eat() {
        System.out.println("eats");
    }
    void breathe() {
        System.out.println("breathe");
    }
}
class Mammal extends Animal {
    void fly() {
        System.out.println("fly");
    }
}