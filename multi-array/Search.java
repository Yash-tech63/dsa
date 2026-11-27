import java.util.*;
public class Search {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int arr[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        System.out.println("Enter the target :");
        int target=sc.nextInt();
        boolean found=false;
       int i=0;
       int j=arr[i].length-1;
       while(i<arr.length && j>=0){
        if(arr[i][j]==target){
            System.out.println("["+i+","+j+"]");
            found=true;
            break;


        }
        else if(arr[i][j]>target){
            j--;
        }
        else{
            i++;
        }
       }
       if(!found){
           System.out.println("Element not found");
       }
    }
}
