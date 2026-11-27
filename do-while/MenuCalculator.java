import java.util.*;
public class MenuCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int n,n1,n2;
       do{
           System.out.println("enter 1 for addition\n"+"enter 2 for substraction\n"+"enter three for multiply\n"+"enter 4 for divide");

           System.out.println("enter 5 exit process");
           n=sc.nextInt();
           if(n==1) {
               n1 = sc.nextInt();
               n2 = sc.nextInt();
               System.out.println("Addition is " + (n1 + n2));
           }
          else if(n==2) {
               n1 = sc.nextInt();
               n2 = sc.nextInt();
               System.out.println("Substraction is " + (n1 - n2));
           }
          else if(n==3) {
               n1 = sc.nextInt();
               n2 = sc.nextInt();
               System.out.println("Multiplition is " + (n1 * n2));
               
           }
          else if(n==4) {
               n1 = sc.nextInt();
               n2 = sc.nextInt();
               System.out.println("Division is " + (float)(n1 / n2));
               if(n2==0) System.out.println("Division is  infinty");
           }
           else{
             System.out.println("invalid input");
           }

       }
       while(n==5);
    }
}
