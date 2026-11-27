class Root{
    public static void main(String[] args){
        int x=10;
        int low=0;
        int high=x;
        int ans=1;
        while(low<=high){
            int mid=low+(high-low)/2;
            long square=(long)mid*mid;
            if(square==x){
                ans=mid;
                break;
            }
           else if(square<x){
                ans=mid;
              low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        System.out.println(ans);
    }
}