
import java.util.Scanner;

class Linear{
    static void Search(int arr[],int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                 System.out.println("element "+arr[i]+" found at "+i);
            }
        }
    }

    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int n=sc.nextInt();
       int arr[]= new int[n];
       for(int i=0;i<n;i++){
           arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
       Linear.Search(arr, target);
    }
}