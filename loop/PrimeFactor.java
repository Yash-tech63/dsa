import java.util.Scanner;

public class PrimeFactor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println("No prime factor");
            return;
        }

        StringBuilder result = new StringBuilder();
        for (int i = 2; i <= Math.sqrt(n); i++) {
            while (n % i == 0) {
                result.append(i).append(" ");
                n /= i;
            }
        }

        if (n > 1) {
            result.append(n);
        }

        if (result.length() == 0) {
            System.out.println("No prime factor");
        } else {
            System.out.println(result.toString().trim());
        }
    }
}