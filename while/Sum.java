
import java.util.Scanner;

class Sum{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        while(n!=0){
            int digit=n%10; // last digit ko leta h
          sum+=digit;
          n=n/10; // last digit ko remove krta h
        }
        System.out.println(sum);
    }
}