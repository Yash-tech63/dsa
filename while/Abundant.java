
import java.util.Scanner;

public class Abundant {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int copy=n;
        for(int i=1;i<=n/2;i++){
            if(n%i==0){
                sum=sum+i;
            }

        }
        System.out.println(sum>copy ?"Abundant":"not");
    }
}
