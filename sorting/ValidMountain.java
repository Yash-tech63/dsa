class ValidMountain{
     public static void main(String[] args) {
        int nums[]={1,2,3,4,5,3,2,1};
        int i=0;
        boolean isMountain=true;
        int j=nums.length-1;
        if(nums.length<3) isMountain=false;
 while(i<nums.length-1){
    if(nums[i]>=nums[i+1]) isMountain=false;
    i++;
    break;
 }
 if(i==0 && i== nums.length) isMountain=false;
 while(j>=0){
    if(nums[j]>=nums[j-1]) isMountain=false;
    j--;
    break;
 }
 if(j==0)isMountain=false;
System.out.println(isMountain);
    }
}