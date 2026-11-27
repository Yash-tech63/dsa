import java.util.*;
public class Salary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char c=sc.nextLine().charAt(0);
        int ex=sc.nextInt();
        sc.nextLine();
        char qualification = sc.nextLine().charAt(0);

        if(c=='m'){
            if(ex>=10 && qualification == 'P'  )System.out.println("salary is = 15000");
            else if(ex>=10 && qualification == 'U'  )System.out.println("salary is = 10000");
            else if(ex<10 && qualification == 'P'  )System.out.println("salary is = 10000");
            else if(ex<10 && qualification == 'U'  )System.out.println("salary is = 7000");

        }
       else if(c=='f'){
            if(ex>=10 && qualification == 'P'  )System.out.println("salary is = 12000");
            else if(ex>=10 && qualification == 'U'  )System.out.println("salary is = 9000");
            else if(ex<10 && qualification == 'P'  )System.out.println("salary is = 10000");
            else if(ex<10 && qualification == 'U'  )System.out.println("salary is = 6000");

        }
        

    }
    
}
