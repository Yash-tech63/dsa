
import java.util.Scanner;

public class Sorted {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int arr[]={12,20,56,78,101};
        Boolean isSorted=true;
        for(int i=0;i<arr.length-1;i++){
           if(arr[i+1]<arr[i]){
            isSorted=false;
            break;
           }
        }
        System.out.println(isSorted?"sorted":"not");
    }}

