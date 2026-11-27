import java.util.*;
public class TwoSum {

    public static void main(String[] args) {
        int arr[] = {1, 2, 4, 7, 3};
        int target = 9;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (map.containsKey(target - arr[i])) {
                System.out.println(map.get(target - arr[i]) + " " + i);
                return;
            } else {

                map.put(arr[i], i);
            }

        }
    }
}

