import java.util.Scanner;

public class AccessRightsChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int VIEW = 1;
        final int EDIT = 2;
        final int DELETE = 4;

        System.out.print("Enter permission code: ");
        int code = sc.nextInt();

        String view;
        String edit;
        String delete;

        if ((code & VIEW) != 0) {
            view = "Yes";
        } else {
            view = "No";
        }

        if ((code & EDIT) != 0) {
            edit = "Yes";
        } else {
            edit = "No";
        }

        if ((code & DELETE) != 0) {
            delete = "Yes";
        } else {
            delete = "No";
        }

        System.out.println("Code " + code
                + " -> View: " + view
                + " | Edit: " + edit
                + " | Delete: " + delete);

        sc.close();
    }
}
