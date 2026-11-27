import java.util.Arrays;
import java.util.Scanner;

public class Selection {
    static void Selectionsort(int arr[],int n){
        for(int i=0;i<n-1;i++){
            int min=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            if(i!=min){
                int temp=arr[i];
                arr[i]=arr[min];
                arr[min]=temp;
            }
        }
           System.out.println(Arrays.toString(arr));
        return;
    }
     public static void main(String[] args){
         int n=5;
         int arr[]=new int [n];
         Scanner sc = new Scanner(System.in);
         for (int idx = 0; idx < arr.length; idx++) {
             arr[idx]=sc.nextInt();
             
         }
        
            Selection.Selectionsort(arr,n);
         }
}
