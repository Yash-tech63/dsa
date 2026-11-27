public class Power {
    public static void main(String[] args) {
        int n=5;
        boolean isPowerof2=true;
        if(n<=0){
            isPowerof2=false;
        }
        while(n!=1){
            if(n%2==0){
                n=n/2;
            }
            else 
            {
                isPowerof2=false;
                break;
            }
        }
        System.out.println(isPowerof2);
    }
}
