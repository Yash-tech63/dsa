
public class Varsha {
    public static void main(String[] args) {
        int n = 7;

        for (int i = 1; i <= n; i++) {

            // V
            for (int j = 1; j <= n; j++) {
                if ((j == 1 && i <= 4) ||
                    (j == n && i <= 4) ||
                    (i == j + 3 && j <= 4) ||
                    (i + j == n + 4 && j >= 4)) {
                    System.out.print("* ");
                } else System.out.print("  ");
            }
            System.out.print("  ");

            // A
            for (int j = 1; j <= n; j++) {
                if ((i == 1 && j > 1 && j < n) ||
                    j == 1 || j == n || i == 4) {
                    System.out.print("* ");
                } else System.out.print("  ");
            }
            System.out.print("  ");

            // R
            for (int j = 1; j <= n; j++) {
                if (j == 1 || (i == 1 && j < n) ||
                    (i == 4 && j < n) ||
                    (j == n && i > 1 && i < 4) ||
                    (i == j + 2 && i > 4)) {
                    System.out.print("* ");
                } else System.out.print("  ");
            }
            System.out.print("  ");

            // S
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == 4 || i == 7 ||
                    (j == 1 && i < 4) ||
                    (j == n && i > 4)) {
                    System.out.print("* ");
                } else System.out.print("  ");
            }
            System.out.print("  ");

            // H
            for (int j = 1; j <= n; j++) {
                if (j == 1 || j == n || i == 4) {
                    System.out.print("* ");
                } else System.out.print("  ");
            }
            System.out.print("  ");

            // A
            for (int j = 1; j <= n; j++) {
                if ((i == 1 && j > 1 && j < n) ||
                    j == 1 || j == n || i == 4) {
                    System.out.print("* ");
                } else System.out.print("  ");
            }

            System.out.println();
        }
    }
}
