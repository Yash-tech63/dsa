import java.util.*;
public class Electricity {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int unit = sc.nextInt();
        if (unit < 100) 
            System.out.println(unit*4.2);
        else if(unit>=100 && unit<=200)System.out.println((unit-100)+unit*6);
        else if(unit>=200 && unit<=400)System.out.println((unit-200)+unit*8);
        else if(unit>400)System.out.println((unit-400)+unit*13);
        
        


    }
}


