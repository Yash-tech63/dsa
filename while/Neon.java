
import java.lang.*;
import java.util.Scanner;
public class Neon {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int copy=n;
        int square=n*n;
        int sum=0;
        while(square!=0){
           int digit=square%10;
           sum=sum+digit;
           square=square/10;
        }
        System.out.println(sum);
        System.out.println(sum==copy ?"Neon number":"not");
    }
}
