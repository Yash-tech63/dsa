import java.util.*;
public class SecondGreatest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
         int[] arr={10,11,13,25,34};
         int greatest=Math.max(arr[0],arr[1]);
         int secondGreatest=Math.min(arr[0],arr[1]);
         for(int i=1;i<arr.length;i++){
            if(arr[i]>greatest){
                secondGreatest=greatest;
                greatest=arr[i];
            }
            else if (arr[i]>secondGreatest) {
                secondGreatest=arr[i];
            }
         }
         System.out.println(secondGreatest);
    }
}
