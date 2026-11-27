
import java.util.Arrays;

class SeparatePosNeg{
    public static void main(String[] args){
        int arr[]={-2,-3,4,5,6,7,8,-9};
        int i=0;
        int j=0;
        while(i<arr.length){
            if(arr[i]<0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
            i++;
        }
        System.out.println(Arrays.toString(arr));
    }
}