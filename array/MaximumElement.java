public class MaximumElement {
    public static void main(String[] args) {
        int arr[]={1,1,0,1,1,1,0};
        int max=arr[0];
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(count==0){
                max=arr[i];
            }
            if(max==arr[i]){
                count++;
            }
            else count--;
        }
        System.out.println(max);
        System.out.println(count);
    }
}
