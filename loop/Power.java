
import java.lang.*;
import java.util.Scanner;

public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int p = sc.nextInt();
       double res=1;
        for (int i = 1; i <= n; i++) {
            res = Math.pow(i, p);
        }
        System.out.println((int) res);
    }
}
