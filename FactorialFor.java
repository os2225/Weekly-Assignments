import java.util.Scanner;

public class FactorialFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        System.out.print("Enter number: ");
        number = input.nextInt();

        if (number > 0) {
            long factorial = 1;

            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }

            System.out.println("Factorial is " + factorial);
        } else {
            System.out.println("Enter a positive integer");
        }

        input.close();
    }
}