import java.util.*;
public class Replacement {
    public static void main(String[] args) {
        int arr[] = {17,18,5,4,6,1};
        arr[arr.length-1]=-1;
        for(int i=0;i<arr.length-1;i++){
            int max=Integer.MIN_VALUE;
            for(int j=i+1;j<arr.length;j++){
                if(max<arr[j]){
                    max=arr[j];
                }
            }
            arr[i]=max;
        }
        System.out.println(Arrays.toString(arr));
    }
}
