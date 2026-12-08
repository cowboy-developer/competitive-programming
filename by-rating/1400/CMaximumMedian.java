//https://codeforces.com/contest/1201/problem/C
import java.util.*;

public class CMaximumMedian {
    static Scanner in = new Scanner(System.in);

    static boolean check(long tarjet, long k, int a[]) {
        long cnt = 0;
        for (int i = 0; i < a.length; ++i) {
            if (a[i] < tarjet)
                cnt += (tarjet - a[i]);
            if (cnt > k)
                return false;
        }
        return cnt <= k;
    }
    public static void main(String[] args) {
        int n = in.nextInt();
        long k = in.nextLong(); // Mejor nextLong() por seguridad
        int[] a = new int[n];

        for (int i = 0; i < n; ++i)
            a[i] = in.nextInt();

        Arrays.sort(a);
        int[] b = Arrays.copyOfRange(a, n / 2, n);

        // Usamos long aquí para evitar el overflow al sumar b[0] + k
        long l = b[0];
        long r = b[0] + k;
        long ans = l;

        while (l <= r) {
            long med = l + (r - l) / 2;

            if (check(med, k, b)) {
                ans = med;
                l = med + 1;
            } else {
                r = med - 1;
            }
        }

        System.out.println(ans);
        in.close();
    }
}
