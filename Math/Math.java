import java.util.Scanner;

public class Math {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the principle ");
        int P = sc.nextInt();
        System.out.println("enter the rate and time");
        double r = sc.nextDouble();
        int t = sc.nextInt();
        double d = 1 + (r / 100.0);
        double e = java.lang.Math.pow(d, t);
        double A = P * e;
        System.out.println("Ci = " + (int) (A - P));
    }
}
