import java.util.Scanner;

public class clockAngle {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String clockTime = sc.next();
        

        String[] parts = clockTime.split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);

        double hoursAngle = ((hours % 12) * 30) + (minutes*0.5);
        double minutesAngle = minutes*6;

        double absAngle = Math.abs(hoursAngle-minutesAngle);
        System.out.println("Smaller Hand Angle at " + clockTime + " -> " + absAngle + " degrees");

    }
}