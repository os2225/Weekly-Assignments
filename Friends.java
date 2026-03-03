import java.util.Scanner;

public class Friends {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int ageAmar, ageAkbar, ageAnthony;
        double heightAmar, heightAkbar, heightAnthony;

        System.out.print("Enter ages of Amar, Akbar, Anthony: ");
        ageAmar = input.nextInt();
        ageAkbar = input.nextInt();
        ageAnthony = input.nextInt();

        System.out.print("Enter heights of Amar, Akbar, Anthony: ");
        heightAmar = input.nextDouble();
        heightAkbar = input.nextDouble();
        heightAnthony = input.nextDouble();

        // Youngest
        if (ageAmar < ageAkbar && ageAmar < ageAnthony)
            System.out.println("Youngest is Amar");
        else if (ageAkbar < ageAmar && ageAkbar < ageAnthony)
            System.out.println("Youngest is Akbar");
        else
            System.out.println("Youngest is Anthony");

        // Tallest
        if (heightAmar > heightAkbar && heightAmar > heightAnthony)
            System.out.println("Tallest is Amar");
        else if (heightAkbar > heightAmar && heightAkbar > heightAnthony)
            System.out.println("Tallest is Akbar");
        else
            System.out.println("Tallest is Anthony");

        input.close();
    }
}