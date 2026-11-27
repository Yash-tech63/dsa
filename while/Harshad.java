
import java.util.Scanner;

public class Harshad {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int copy=n;
        int sum=0;
        while(n!=0){
            int digit=n%10;
            sum+=digit;
            n=n/10;
        }
        System.out.println(sum);
        System.out.println(copy%sum==0?"harshad number":"not");
    }
}
