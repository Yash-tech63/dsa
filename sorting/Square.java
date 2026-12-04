import java.util.Arrays;

public class Square {
 public static void main(String[] args){
    int nums[]={1,2,3,4,-5};
    for(int i=0;i<nums.length;i++){
        nums[i]=nums[i]*nums[i];
    }
    int i=0;
    int j=nums.length-1;
    while(i<=j){
        if(nums[i]>=nums[j]){
            int temp=nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
            j--; 
        }
        i++;
    }
    System.out.println(Arrays.toString(nums));
 }
}
