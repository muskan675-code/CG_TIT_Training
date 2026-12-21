import java.util.Scanner;

public class UniversityScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three subject marks: ");
        double marks1 = sc.nextDouble();
        double marks2 = sc.nextDouble();
        double marks3 = sc.nextDouble();

        double percentage = (marks1 + marks2 + marks3) / 3.0;
        double score = percentage / 10.0;

        String standing;

        if (marks1 < 40 || marks2 < 40 || marks3 < 40) {
            standing = "Fail";
        } else if (score >= 8.5 && marks1 >= 50
                && marks2 >= 50 && marks3 >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else if (score >= 4.0) {
            standing = "Pass";
        } else {
            standing = "Fail";
        }

        System.out.println("Percentage: " + percentage + "% | Score: " + score + "/10 | Standing: " + standing);

        sc.close();
    }
}