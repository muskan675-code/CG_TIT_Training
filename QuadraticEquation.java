
import java.util.Scanner;

public class QuadraticEquation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a:");
        double a = sc.nextDouble();

        System.out.println("Enter b:");
        double b = sc.nextDouble();

        System.out.println("Enter c:");
        double c = sc.nextDouble();
        if (a == 0) {
            System.out.println("Not a Quadratic Equation");
        }
        else {
            double D = b * b - 4 * a * c;

            System.out.println("Discriminant: " + String.format("%.2f", D));

            if (D > 0) {

                double root1 = (-b + Math.sqrt(D)) / (2 * a);
                double root2 = (-b - Math.sqrt(D)) / (2 * a);
                System.out.println("Nature: Two Real Roots");
                System.out.println("Root 1: " + String.format("%.2f", root1));
                System.out.println("Root 2: " + String.format("%.2f", root2));
            }

            else if (D == 0) {
                double root = -b / (2 * a);
                System.out.println("Nature: Repeated Real Root");
                System.out.println("Root: " + String.format("%.2f", root));
            }

            else {
                System.out.println("Nature: Complex (No Real Roots)");
            }
        }

        sc.close();
    }
}