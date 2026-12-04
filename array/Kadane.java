public class Kadane {
    public static void main(String[] args) {
        int arr[]={-1,2,3,-1,0,0,-3,-4};
        int max=arr[0];
        int sum=0;

        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            max=Math.max(max,sum);
            if(sum<0){
                sum=0;
            }
        }
        System.out.println(max);
    }
}
