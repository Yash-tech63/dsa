
import java.lang.*;
import java.util.Arrays;
import java.util.Scanner;
class Bubble{
    static void bubblesort(int arr[],int n){
        for (int i = 0; i<n; i++) {
            for(int j=0;j<n-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    public static void main(String[] args){
         int n=5;
         int arr[]=new int [n];
         Scanner sc = new Scanner(System.in);
         for (int idx = 0; idx < arr.length; idx++) {
             arr[idx]=sc.nextInt();
             
         }
        
            Bubble.bubblesort(arr,n);
         }
    }
