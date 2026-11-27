import java.util.*;
public class Sum {
    

 public static void main(String[] args) {
        int[] arr = {1, 2, 1, 2, 2, 1, 2, 1, 2, 3, 4, 5, 3, 5,6};
        HashMap<Integer, Integer> frequency = new HashMap<>();

        for (int number : arr) {
            frequency.put(number, frequency.getOrDefault(number, 0) + 1);
        }
        int sum=0;
        for (int key : frequency.keySet()) {
            if (frequency.get(key) == 1) {
                sum+=key;
            }
        }
        System.out.println(sum);
    }
}