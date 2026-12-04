public class Pivot {
    public static void main(String[] args) {
        int arr[] = { 0,0,1,0,0 };
      int x=0;
      int y=0;
      int temp=-1;
      for(int i=0;i<arr.length;i++){
       x+=arr[i];
      }
      for(int i=0;i<arr.length;i++){
        if(y==x-y-arr[i]) {
            temp=i;
        }
        else {
            y+=arr[i];
        }
      }
     System.out.println(temp);
    }
}