import java.util.Arrays;

class RightRotation {

    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
        int k = 3;

        k %= arr.length;
        int temp[] = new int[k];
        for (int i = 0; i < k; i++) {
            temp[i] = arr[arr.length - k + i];
        }
        for (int i = arr.length - k - 1; i >= 0; i--) {
            arr[i + k] = arr[i];
        }
for(int i=0;i< temp.length;i++){
          arr[i]=temp[i];
      }
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(temp));
    }
}
