public class Constructor {
  int a;
  int b;

  Constructor(){
    a=10;
    b=12;
    int sum=a+b;
    System.out.println(sum);
  }
  Constructor(int a,int b){
    this.a=a;
    this.b=b;
    int sum=this.a+this.b;
    System.out.println(sum);
  }
  Constructor(Constructor add3){
    a=add3.a;
    b=add3.b;
  }
  public static void main(String[] args) {
      Constructor add =new Constructor();
      Constructor add2=new Constructor(4,5);
      Constructor add3= new Constructor(add2);
  }}


