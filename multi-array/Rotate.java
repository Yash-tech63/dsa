import java.util.*;

public class Rotate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input rows and columns (For 90 deg rotation, keep M = N)
        int m = sc.nextInt();
        int n = sc.nextInt();
        int arr[][] = new int[m][n];

        // 1. Matrix Input Lena
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // 2. STEP 1: Transpose Matrix (Swap elements across main diagonal)
        for (int i = 0; i < m; i++) {
            // j = i + 1 se start hoga taaki elements dubara swap hokar purane jaise na ho jayein
            for (int j = i + 1; j < n; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        // 3. STEP 2: Reverse Each Row Horizontally
        for (int i = 0; i < arr.length; i++) {
            int p = 0;
            int q = arr[i].length - 1;

            while (q > p) {
                int temp = arr[i][p];
                arr[i][p] = arr[i][q];
                arr[i][q] = temp;
                q--;
                p++;
            }
        }

        // 4. Final Output Print Karna
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
