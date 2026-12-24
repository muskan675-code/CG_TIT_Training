public class BestStreak {
    public static void main(String[] args) {

        int[] a = {-2, 1, -3, 4, -1, 2, 1, -5};

        int current = a[0];
        int max = a[0];

        for (int i = 1; i < a.length; i++) {


            current = Math.max(a[i], current + a[i]);
            max = Math.max(max, current);
        }
        System.out.println("Best Unbroken Streak Total: " + max);
    }
}
