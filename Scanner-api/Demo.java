import java.util.Scanner;
public class Demo{
    public void main(String[] args){
       Scanner sc = new Scanner(System.in);
    char ch = sc.nextLine().charAt(4);
       System.out.println("character ="+ch);
       System.out.println("use hnext");
       while(sc.hasNext()){
        System.out.println(sc.next());
       }
       
       sc.nextLine();
       System.out.println("enter your name");
       String name = sc.nextLine();
       System.out.println("name = "+name);
       int age = sc.nextInt();
       System.out.println("age"+age);

    }
}