public class BuySell {
    public static void main(String[] args) {
        int arr[]={3,3,5,0,0,3,1,4};
        int buy1=Integer.MAX_VALUE;
        int profit1=0;
        int buy2=Integer.MAX_VALUE;
        int profit2=0;
        for(int i=0;i<arr.length;i++){
            buy1=Math.min(arr[i],buy1);
            profit1=Math.max(profit1,arr[i]-buy1);
            buy2=Math.min(buy2,arr[i]-profit1);
            profit2=Math.max(profit2,arr[i]-buy2 );

        }
        System.out.println(profit2);
    }
}