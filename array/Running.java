
import java.util.Arrays;

public class Running {
    public static void main(String[] args) {
        int arr[]={-1,-3,5,7};
  int sum=0;
  for(int i=0;i<arr.length;i++){
    sum+=arr[i];
    arr[i]=sum;
  }
  System.out.println(Arrays.toString(arr));
    }
}
