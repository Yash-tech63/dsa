public class FirstMissingPositive{
    public static void main(String[] args){
        int nums[]={7,8,9,11,12};
        int i=0;
        int missing=1;
        while(i<nums.length){
            int cid=nums[i]-1;
            if(nums[i]>0 && nums[i]<=nums.length && nums[i]!=nums[cid]){
                int temp= nums[i];
                nums[i]=nums[cid];
                nums[cid]=temp;
            }
            else{
                i++;
            }
            for(int j=0;j<nums.length;j++){
                if(j+1!=nums[j]){
                    missing=j+1;
                    break;
                }
            }
        }
        System.out.println(missing);
    }
}