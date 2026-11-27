public class Greatestdivision{
    public static  int GCD(int a , int b , int min){
        if(min==1)
            return 1;
        if(a%min==0 && b%min==0)
            return min;
        return GCD(a,b,min-1);
    }
    public static void main(String[] args) {
        int a=12;
        int b=36;
        int res=GCD(a, b, Math.min(a, b));
        System.out.println(res);
    }
}