import java.util.Scanner;

public class Automorphic {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int copy = n;
        int count = 0;

        // Count digits
        while (n != 0) {
            count++;
            n = n / 10;
        }

        // Square of original number
        int square = copy * copy;

        // Last digits extract
        int res = square % (int) Math.pow(10, count);

        System.out.println(res == copy ? "automorphic" : "not");
    }
}