public class Missing {
    public void swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public void missingNumber(int arr[]) {
        int i = 0;
        while (i < arr.length) {
            int correctIndex = arr[i];
            if (arr[i] < arr.length && arr[i] != arr[correctIndex]) {
                swap(arr, i, correctIndex);
            } else {
                i++;
            }
        }

        for (int index = 0; index < arr.length; index++) {
            if (arr[index] != index) {
                System.out.println("missing number is " + index);
                return;
            }
        }
    
        System.out.println("missing number is " + arr.length);
    }

    public static void main(String[] args) {
        int arr[] = {0, 3, 1};
        Missing ob = new Missing();
        ob.missingNumber(arr); 
    }
}
