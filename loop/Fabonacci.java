
import java.util.Scanner;

public class Fabonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
       int first=0;
       int second=1;
       int next;
       int sum=0;
       StringBuilder result = new StringBuilder();
       for(int i=0;i<n;i++){
        result.append(first);
        if(i!=n){
          result.append(" ");
        }
        if(i%2==0){
          sum+=i;
        }
        next=first+second;
        first=second;
        second=next;
       }
       System.out.println(result.toString().trim());
       System.out.println("sum of even idexed number is "+sum);
    }
}
