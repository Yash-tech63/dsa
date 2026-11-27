
import java.util.*;

public class Sum {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int [] arr;
        arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        double mean =0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            mean=sum/n;
        }
        System.out.println("array of sum is "+sum+" and mean is "+mean);

    }
    
}
