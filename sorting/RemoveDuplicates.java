
class RemoveDuplicates{
    public static void main(String[] args) {
        int nums[]={1,2,2,3,4,5,5,6};
       int i=0; int j=1;
    while(i<nums.length-1){
        if(nums[i]!=nums[i+1]){
            nums[j]=nums[i+1];
            j++;
            
        }
        i++;
    }
    System.out.println(j);
    
    }
}