import java.util.Scanner;

public class Harshad {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number, sum = 0, temp;

        System.out.print("Enter number: ");
        number = input.nextInt();

        temp = number;

        while (temp != 0) {
            sum += temp % 10;
            temp /= 10;
        }

        if (number % sum == 0)
            System.out.println("Harshad Number");
        else
            System.out.println("Not a Harshad Number");

        input.close();
    }
}