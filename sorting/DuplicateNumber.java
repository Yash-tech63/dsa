public class DuplicateNumber {
    public void swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public void duplicateNumber(int arr[]) {
        int i = 0;
        while (i < arr.length) {
            int correctIndex = arr[i] - 1;
            if (correctIndex >= 0
                    && correctIndex < arr.length
                    && arr[i] != arr[correctIndex]) {
                swap(arr, i, correctIndex);
            } else {
                i++;
            }
        }

        for (int index = 0; index < arr.length; index++) {
            if (arr[index] != index + 1) {
                System.out.println("Duplicate number is " + arr[index]);
                return;
            }
        }
    }

    public void duplicateNumbber(int arr[]) {
        duplicateNumber(arr);
    }

    public static void main(String[] args) {
        int arr[] = {3, 3, 2, 1, 4, 5, 6, 7};
        DuplicateNumber ob = new DuplicateNumber();
        ob.duplicateNumber(arr);
    }
}