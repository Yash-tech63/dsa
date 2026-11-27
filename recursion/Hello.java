
import java.util.Scanner;

class Hello{
    static void fun(int n){
      if(n==1){
        return ;
      }
      System.out.println("hello world");
      fun(n-1);
    }
    public static void  main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        fun(n);
    }
}