public class BestProfit{
    public static void main(String[] args){
        int prices[]={1,2,3,4,5};
int min=prices[0];
int maxProfit=0;
for(int i=0;i<prices.length;i++){
    min=Math.min(min,prices[i]);
   int profit=prices[i]-min;
   maxProfit=Math.max(profit,maxProfit);
}
System.out.println(maxProfit);
    }
}