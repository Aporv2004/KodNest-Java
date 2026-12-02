import java.util.*;

public class demo3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("The age entered is: " + age);
        System.out.println("Enter your height: ");
        float height = sc.nextFloat();
        System.out.println("Entered height is: " + height);
        sc.nextLine();
        System.out.println("Enter your full name: ");
        String fname = sc.nextLine();
        System.out.println("The name entered is: " + fname);
    }
}
