
import java.util.Scanner;

public class Area {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("enter the number for area");
        System.out.println("enter the number 1 for area of square");
        System.out.println("enter the number 2 for area of rectangle");
        System.out.println("enter the number 3 for area circle");
        int n=sc.nextInt();
       switch (n) {
           case 1 :{
            System.out.println("enter side of square");
            int s=sc.nextInt();

            int area=(int)Math.pow(s,2);
            System.out.println("area of sqaure is "+area);
            break;
           }
           case 2:{
            System.out.println("enter length and breadth");
             int a=sc.nextInt();
             int b=sc.nextInt();
             int area=a*b;
             System.out.println("area of rectangle is "+area);
             break;
           }
           case 3:{
            System.out.println("enter radius of circle");
            double r=sc.nextDouble();
            double area=3.14*Math.pow(r,2);
            System.out.println("area of cirlce is "+area);
            
            break;
           }
               
           default: System.out.println("invalid input");
       }

    }
}
