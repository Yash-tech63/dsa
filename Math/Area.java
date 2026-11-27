import java.util.*;

public class Area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length and breadth of rectangle");
        int l = sc.nextInt();
        int b = sc.nextInt();
        int area = l*b;
        int perimeter = 2*(l+b);
        System.out.println(perimeter);
    }}

