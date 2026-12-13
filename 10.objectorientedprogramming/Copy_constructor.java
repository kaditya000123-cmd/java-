public class Copy_constructor {
    public static void main(String[] args) {
        Student S1 = new Student();
        S1.name = "Aditya";
        S1.roll = 19;
        S1.password = "ABCD";
        
        // Initialize the array for S1
        S1.marks = new int[3]; 
        S1.marks[0] = 100;
        S1.marks[1] = 90;
        S1.marks[2] = 80;

        // Create S2 using Shallow Copy
        Student S2 = new Student(S1);
        S2.password="XYZ";
        
        // Proof of Shallow Copy: Changing S2 marks affects S1
        S2.marks[0] = 100; 

        System.out.println("S1's marks[0] is now: " + S1.marks[0]); // Will print 555
        for(int i = 0; i < 3; i++) {
            System.out.println("S2 Mark " + i + ": " + S2.marks[i]);
        }
    }
}

class Student {
    String name;
    int roll;
    String password;
    int marks[];

    // Shallow Copy Constructor
    Student (Student S1) {
        this.name = S1.name;
        this.roll = S1.roll;
        // Pointing to the same array reference
        this.marks = S1.marks; 
    }

    Student() {
        System.out.println("Constructor is called..");
    }
    Student (String name) {
        this.name=name;
    }
    Student (int roll) {
        this.roll=roll;
    }
}
// Ans 100,90,80