import java.util.Scanner;

public class Insertion {
    static void insertion(int arr[],int n){
        for(int i=1;i<n;i++){
            int key=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
         arr[j+1]=key;
        }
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
