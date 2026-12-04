import java.util.Arrays;

class LeftRotation {

    public static void main(String[] args) {
      int arr []={10,20,30,40,50};// 40,50,10,20,30
      int k=3;
      int temp[]= new int[k];
      for(int i=0;i< temp.length;i++){
          temp[i]=arr[i];

      }
      for(int i=k;i< arr.length;i++){
          int j=i-k;
          arr[i-k]=arr[i];
      }
      for(int i=0;i< temp.length;i++){
          arr[arr.length-k+i]=temp[i];
      }
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(temp));


    }
}
