
import java.util.*;

public class RightRotation {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
         int k=sc.nextInt();
         for(int j=1;j<=k;j++){
             int temp=arr[arr.length-1];
         for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0]=temp;
         }
        System.out.println(Arrays.toString(arr));
    }}

