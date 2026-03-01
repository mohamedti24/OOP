import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number 1: ");
        double n1 = input.nextDouble();

        System.out.print("Enter number 2: ");
        double n2 = input.nextDouble();

        System.out.print("Enter number 3: ");
        double n3 = input.nextDouble();

        Math m = new Math(n1, n2, n3);

        System.out.println("Add = " + m.add());
        System.out.println("Divide = " + m.divide());
        System.out.println("Multiply = " + m.multiply());

        input.close();
    }
}