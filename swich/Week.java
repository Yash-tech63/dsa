
import java.util.Scanner;

public class Week {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int day=n%7;
        switch (day) {
            case 1: System.out.println("monday");
            break;
                case 2:System.out.println("tuesday");
                break;
                case 3:System.out.println("wednesday");
                break;
                case 4:System.out.println("thursday");
                break;
                case 5:System.out.println("friday");
                break;
                case 6:System.out.println("saturday");
                case 7,0:System.out.println("sunday");
                break;
                
            default:
                System.out.println("invalid input ");
        }
    }}

