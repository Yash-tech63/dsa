public class Factor {
    public  static void main(String[] args){
        int n=1000;
        int sum=0;
        for(int i=1;i<=n/2;i++){
            if(n % i ==0){
                 sum=sum+i;
                if(i==n/2)System.out.println(i);
                else System.out.print(i+" , ");

            }
        }
        System.out.println(sum);
    }
    
}
