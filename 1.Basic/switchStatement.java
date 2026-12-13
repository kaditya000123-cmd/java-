import java.util.*;

public class switchStatement {

    public static void main(String[] args) {

        System.out.print("Enter month: ");

        Scanner sc = new Scanner(System.in);

        int month = sc.nextInt();

        switch (month) {

            case 1:
                System.out.println("Jan");
                break;

            case 2:
                System.out.println("Feb");
                break;

            case 3:
                System.out.println("Mar");
                break;

            default:
                System.out.println("Invalid month");
        }

        sc.close();
    }
}