public class Sum {
    public static int SOD(int n){
        int sum=0;
        if(n==0){
            return 0;
        }
        int digit=n%10;
        sum+=digit;
        return sum+SOD(n/10);

    }
    public static void main(String[] args) {
        int n=1234;
        System.out.println(SOD(n));
    }
}
