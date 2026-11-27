
import java.util.Scanner;

public class CountVowel {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the string: ");
        String s=sc.nextLine();
        int v=0,c=0,sp=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            switch (ch) {
                case 'a','e','i','o','u'->v++;
                case ' '->sp++;
                default->c++;
                    
                   
            }
        }
        System.out.println("vowels are "+v);
        System.out.println("consonants are "+c);
        System.out.println("spaces are "+sp);
        
    }}

