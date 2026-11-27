
import java.util.Scanner;

public class Binary {
    static int search(int arr[],int target){
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target)
                return mid;
            
            else if(arr[mid]>target)
                 high = mid-1;
            else low = mid+1;    

        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter sorted elements of array,:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        int index=Binary.search(arr, target);
        if(index==-1)System.out.println("not found");
        else System.out.println("element found at "+index);
    }
}
