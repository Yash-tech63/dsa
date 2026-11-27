
import java.util.*;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int arr[]={1,2,3,4,5};
        int rev[]=new int[arr.length];
        int i=arr.length-1;
        for(int j=0;j<rev.length;j++){
           rev[j]=arr[i];
            i--;
        }
        System.out.println(Arrays.toString(rev));
        // no extra space 
        System.out.println("reverse array with no extra space");
        int [] arr1= {5,4,3,2,1};
       int k=0;
       int j=arr1.length-1;
           while(j>k) {
               int temp = arr1[k];
               arr1[k]=arr1[j];
               arr1[j]=temp;
               k++;
               j--;

       }

        System.out.println(Arrays.toString(arr));

    }}

