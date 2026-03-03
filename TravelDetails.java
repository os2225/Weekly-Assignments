import java.util.Scanner;

public class TravelDetails {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name, fromCity, viaCity, toCity;
        double fromToVia, viaToFinalCity;
        double timeFromToVia, timeViaToFinalCity;

        System.out.print("Enter name: ");
        name = input.nextLine();

        System.out.print("Enter from city: ");
        fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        toCity = input.nextLine();

        System.out.print("Enter distance from to via (in km): ");
        fromToVia = input.nextDouble();

        System.out.print("Enter distance via to final city (in km): ");
        viaToFinalCity = input.nextDouble();

        System.out.print("Enter time from to via (in minutes): ");
        timeFromToVia = input.nextDouble();

        System.out.print("Enter time via to final city (in minutes): ");
        timeViaToFinalCity = input.nextDouble();

        double totalDistance = fromToVia + viaToFinalCity;
        double totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name 
                + " from " + fromCity + " to " + toCity 
                + " via " + viaCity + " is " + totalDistance 
                + " km and the Total Time taken is " 
                + totalTime + " minutes");

        input.close();
    }
}