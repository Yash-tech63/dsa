import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // Create Scanner and Random objects
        int computer=(int)(Math.random()*100)+1;
        int user;
        int attempts=0;
        do { 
            System.out.println("enter your guess number :");
            user=sc.nextInt();
            if(user>computer){
                System.out.println("you are too high please enter low value");
                attempts++;
            }
            else if(user<computer){
            System.out.println("you are too low please write high value");
            attempts++;
            }
            else{
                System.out.println("congratulation you won with "+attempts+"  attempts");
            }

            
        } while (computer!= user);
    }
}
