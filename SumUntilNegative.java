import java.util.Scanner;

public class SumUntilNegative {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total = 0.0;

        while (true) {
            System.out.print("Enter number: ");
            double value = input.nextDouble();

            if (value <= 0)
                break;

            total += value;
        }

        System.out.println("Total is " + total);

        input.close();
    }
}