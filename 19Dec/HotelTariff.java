
import java.util.Scanner;

public class HotelTariff {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter room type (S/D/U):");
        char room = sc.next().charAt(0);

        System.out.println("Enter number of nights:");
        int nights = sc.nextInt();

        System.out.println("Peak season (Yes/No):");
        String peak = sc.next();

        System.out.println("Weekend (Yes/No):");
        String weekend = sc.next();

        System.out.println("Breakfast (Yes/No):");
        String breakfast = sc.next();

        double rate;

        switch (room) {
            case 'S':
                rate = 2500;
                break;

            case 'D':
                rate = 4000;
                break;

            case 'U':
                rate = 7000;
                break;

            default:
                System.out.println("Invalid room type");
                sc.close();
                return;
        }

        if (peak.equalsIgnoreCase("Yes")) {
            rate = rate + (rate * 0.25);
        }

        if (weekend.equalsIgnoreCase("Yes")) {
            rate = rate + 500;
        }

        if (breakfast.equalsIgnoreCase("Yes")) {
            rate = rate + 350;
        }

        double total = rate * nights;

        System.out.println("Nightly Rate: Rs " + rate);
        System.out.println("Total Bill: Rs " + total);

        sc.close();
    }
}