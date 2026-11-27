import java.lang.Math;
import java.util.*;
public class Countprime {
    public static void main(String[] args) {
        int n=5;
        int count =0;
     boolean isPrime[]= new boolean[n+1];
     Arrays.fill(isPrime, true);
        for(int i=2;i<=(int)Math.sqrt(n);i++){
     if(isPrime[i]){
            for(int j=i*i;j<n;j+=i){
                isPrime[j]=false;
            }
        }
        }
        for(int i=2;i<n;i++){
            if(isPrime[i])
                count++;

        }
        System.out.println(count);
    }
}
