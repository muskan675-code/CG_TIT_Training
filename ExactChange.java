import java.util.Scanner;

public class ExactChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter paid amount:");
        int paid = sc.nextInt();

        System.out.println("Enter ticket fare:");
        int fare = sc.nextInt();

        if (paid < fare) {
            System.out.println("Insufficient amount");
            sc.close();
            return;
        }

        int change = paid - fare;

        System.out.println("Change Owed: Rs " + change);

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int i = 0; i < notes.length; i++) {
            int count = change / notes[i];

            if (count > 0) {
                System.out.print(notes[i] + "x" + count + " ");
            }

            change = change % notes[i];
        }

        sc.close();
    }
}