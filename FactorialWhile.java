import java.util.Scanner;

public class FactorialWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number;
        System.out.print("Enter number: ");
        number = input.nextInt();

        if (number > 0) {
            long factorial = 1;
            int i = 1;

            while (i <= number) {
                factorial *= i;
                i++;
            }

            System.out.println("Factorial is " + factorial);
        } else {
            System.out.println("Enter a positive integer");
        }

        input.close();
    }
}