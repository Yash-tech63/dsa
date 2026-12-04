
import java.util.Arrays;

public class SortArrayByParity {
    public static void main(String[] args){
        int arr[]={3,1,2,4};
        int k=0;
        int temp[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                temp[k++]=arr[i];
            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2!=0){
                temp[k++]=arr[i];
            }
            }
            
        System.out.println(Arrays.toString(temp));
    }
}
