import java.util.Arrays;

public class SumofTwo {
    public static void main(String[] args){
        int arr1[]={1,2,3,4};
        int arr2[]={4,5,6,7};
        int arr3[]=new int[arr1.length];
     for(int i=0;i<arr3.length;i++){
        arr3[i]=arr1[i]+arr2[i];
     }
      for (int value : arr3) {
          System.out.print(value + " ");
      }
    }
}
