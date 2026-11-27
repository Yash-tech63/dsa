
import java.util.*;

class Frequency {
    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 3, 1, 2};

        HashMap<Integer, Integer> frequency = new HashMap<>();

       for(int i=0;i<nums.length;i++){
        if(frequency.containsKey(nums[i])){
            frequency.put(nums[i],frequency.get(nums[i])+1);
        }
        else frequency.put(nums[i],1);
       }

        System.out.println(frequency);
    }
}
