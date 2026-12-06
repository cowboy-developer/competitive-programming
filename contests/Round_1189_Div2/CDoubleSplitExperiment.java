import java.util.*;

public class CDoubleSplitExperiment {
    static Scanner in = new Scanner(System.in);
    
static void solve() {
    int n = in.nextInt();

    // 1. Usamos long para evitar desbordamientos en sumas y multiplicaciones
    long[] arr = new long[n + 1];
    for (int i = 1; i <= n; ++i) {
        arr[i] = in.nextLong();
    }

    // 2. Creamos un arreglo NUEVO para pref (sin hacer pref = arr)
    long[] pref = new long[n + 1];
    for (int i = 1; i <= n; ++i) {
        pref[i] = pref[i - 1] + arr[i];
    }

    long ans = 0;

    // 3. Dos ciclos anidados para evaluar TODOS los pares (i, j) con 1 <= i < j < n
    for (int i = 1; i <= n - 2; ++i) {
        for (int j = i + 1; j <= n - 1; ++j) {
            long a = pref[i];              // Suma del 1er subarreglo: [1 .. i]
            long b = pref[j] - pref[i];    // Suma del 2do subarreglo: [i+1 .. j]
            long c = pref[n] - pref[j];    // Suma del 3er subarreglo: [j+1 .. n]

            if (a * c == b) {
                ++ans;
            }
        }
    }

    System.out.println(ans);
}
    public static void main(String[] args) {
        int t = in.nextInt();
        while(t-- > 0)
            solve();

        in.close();
    }
}