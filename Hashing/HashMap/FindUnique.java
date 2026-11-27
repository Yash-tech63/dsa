import java.util.HashMap;

class FindUnique {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 2, 2, 1, 2, 1, 2, 3, 4, 5, 3, 5};
        HashMap<Integer, Integer> frequency = new HashMap<>();

        for (int number : arr) {
            frequency.put(number, frequency.getOrDefault(number, 0) + 1);
        }

        for (int number : arr) {
            if (frequency.get(number) == 1) {
                System.out.println(number);
            }
        }
    }
}