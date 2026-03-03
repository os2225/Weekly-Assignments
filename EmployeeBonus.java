import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double salary;
        int years;

        System.out.print("Enter salary: ");
        salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        years = input.nextInt();

        if (years > 5) {
            double bonus = salary * 0.05;
            System.out.println("Bonus amount is " + bonus);
        } else {
            System.out.println("No bonus applicable");
        }

        input.close();
    }
}