public class Student {
    static int age ;
    String name ;
    long contact_no ;
void assignValue(int a,String n,long c,Student add){
    add.age=a;
    add.name=n;
    add.contact_no=c;


}

    public static void main(String[] args) {
        Student yash = new Student();
//        yash.name="yash";
//        yash.age=20;
//        yash.contact_no=1234;
        yash.assignValue(20,"yash",1234,yash);
        System.out.println(yash.name);
        Student akash = new Student();
        akash.assignValue(21,"akash",12345,akash);
        System.out.println(akash.age);
        // Yeh kisi bhi size ki unsorted matrix par chalega
        //1000
    }
}