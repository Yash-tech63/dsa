import java.util.Scanner;

public class Railway {
    String name;
    String coach;
    long phone;
    int amt;
    int totalamt;
    Scanner sc=new Scanner(System.in);
    Railway(){
        name="";
        coach="";
        phone=0;
        amt=0;
        totalamt=0;

    }
    void accept(){
        System.out.println("enter the name :");
        this.name = sc.nextLine();
        System.out.println("enter the coach FirstAC ,SecondAC,ThirdAC and sleeper");
        this.coach=sc.nextLine();
        System.out.println("enter the phone number");
        this.phone=sc.nextLong();
        System.out.println("enter the amount");
        this.amt=sc.nextInt();

    }
    void calculate(){

        if(this.coach.equals("FirstAC")){
            this.totalamt=this.amt+700;
        } else if (this.coach.equals("SecondAC")) {
            this.totalamt=this.amt+500;
        }
         else if (this.coach.equals("ThirdAC")) {
            this.totalamt=this.amt+250;
        }
         else{
             this.totalamt=this.amt;
        }
    }
    void display(){
        System.out.println("NAME: "+this.name);
        System.out.println("COACH: "+this.coach);
        System.out.println("MOBILE NUMBER: "+this.phone);
        System.out.println("TOTAL AMT: "+totalamt);
    }
    public static void main(String[] args){
        Railway obj=new Railway();
        obj.accept();
        obj.calculate();
        obj.display();
    }
}
