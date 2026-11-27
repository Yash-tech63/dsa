import java.util.Scanner;

public class CabService {
        double bill, km ;
        String carType ;
    Scanner sc=new Scanner(System.in);

    CabService() {
        bill = km = 0;
        carType = "";
    }
        void accept() {
            System.out.println("Select the carTpe AC or NON AC");
            this.carType = sc.nextLine();
            System.out.println("enter the distance");
            km=sc.nextInt();
        }
        void calculate () {
            if (this.carType.equals("AC")) {
                if (this.km < 5) this.bill = 150;
                else this.bill=150+10*(km-5);
            } else {
                if (this.km < 5) this.bill = 120;
                else this.bill = 120+ 8 * (km-5);
            }
        }
        void display(){
            System.out.println("CAR TYPE: "+carType);
            System.out.println("KM TRAVELLED: "+km);
            System.out.println("Total Bill: "+bill);
        }


    public static void main(String[] args){
        CabService obj=new CabService();
        obj.accept();
        obj.calculate();
        obj.display();
    }
}
