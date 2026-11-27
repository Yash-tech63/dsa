
import java.util.*;

class LeftRotation{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int k=sc.nextInt();
        int arr[]={12,23,31,24,56};
        for(int j=1;j<=k;j++){
            int temp=arr[0];
        for(int i=0;i<arr.length-1;i++){
            arr[i]=arr[i+1];
        }
        arr[arr.length-1]=temp;
        }
        
        System.out.println(Arrays.toString(arr));
    }
}