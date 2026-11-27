import java.util.*;

public class Sum {
    public void main(String[] args){
        Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
        int b =  sc.nextInt();
        System.out.println("Sum ="+(a+b));
        
          int c=a;
          a=b;
          b=c;
          System.out.println("a = "+a+"b = "+b);
    }
}
