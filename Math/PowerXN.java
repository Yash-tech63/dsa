public class PowerXN {
    // Added 'static' here
    static double Solve(int x, int n) {
        if (n == 0) return 1;
        
        double ans = Solve(x, n / 2);
        
        if (n % 2 == 0) {
            return ans * ans;
        }
        return ans * ans * x;
    }

    public static void main(String[] args) {
        int x = 2;
        int n = 10;
        double result = Solve(x, n);
        System.out.println(result);
    }
}
