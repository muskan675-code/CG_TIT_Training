import java.util.Scanner;

public class WareHouseOverlap {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Zone 1 bottom-left coordinates:");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();

        System.out.println("Enter Zone 1 top-right coordinates:");
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();

        System.out.println("Enter Zone 2 bottom-left coordinates:");
        int x3 = sc.nextInt();
        int y3 = sc.nextInt();

        System.out.println("Enter Zone 2 top-right coordinates:");
        int x4 = sc.nextInt();
        int y4 = sc.nextInt();

        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {

            int area = Math.abs(width * height);

            System.out.println("Zones Overlap: Yes | Overlap Area: " 
                    + area + " sq.m");
        }
        else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }

        sc.close();
    }
}