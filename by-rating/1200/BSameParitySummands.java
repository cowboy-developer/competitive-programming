import java.util.*;

public class BSameParitySummands {
    static Scanner in = new Scanner(System.in);
    
    static void solve(int n, int k){
        System.out.println("YES");
        if (n % 2 == 0 && k % 2 == 1) {
            for (int i = 1; i < k; ++i) {
                System.out.print(2 + " ");
            }
            System.out.println(n - 2 * (k - 1));
        } else {
            for (int i = 1; i < k; ++i) {
                System.out.print(1 + " ");
            }
            System.out.println(n - (k - 1));
        }
    }

    public static void main(String[] args) {
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt();
            int k = in.nextInt();

            if (n < k || (n % 2 == 1 && k % 2 == 0) || (n % 2 == 0 && k % 2 == 1 && k > n / 2)) {
                System.out.println("NO");
            } else {
                solve(n, k);
            }
        }
        in.close();
    }
}

