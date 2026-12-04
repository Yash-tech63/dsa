public class RealMergeSort {
    void Divide(int arr[], int f, int l) {
        if (f >= l) return;
        int mid = (f + l) / 2;
        Divide(arr, f, mid);
        Divide(arr, mid + 1, l);
        merge(arr, f, mid, l);
    }

    void merge(int arr[], int f, int mid, int l) {
        int[] temp = new int[l - f + 1];
        int i = f, j = mid + 1, k = 0;
        while (i <= mid && j <= l) {
            if (arr[i] < arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= l) {
            temp[k++] = arr[j++];
        }
        for (int index = 0; index < temp.length; index++) {
            arr[f + index] = temp[index];
        }
    }

    public void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        int arr[] = {12, 11, 13, 5, 6, 7};
        RealMergeSort ob = new RealMergeSort();
        ob.Divide(arr, 0, arr.length - 1);
        ob.printArray(arr);
    }
}
