import java.util.*;

public class EScuza {
    static Scanner in = new Scanner(System.in);
    
    public static int upperBound(int a[], int start, int end, int key) {
        int s = start;
        int e = end - 1;
        int ans = end; // Si no hay un número mayor, devuelve `end` (equivale a v.end())

        while (s <= e) {
            int mid = s + (e - s) / 2; // Evita overflow

            if (a[mid] > key) {
                ans = mid;    // Posible respuesta encontrada
                e = mid - 1;  // Sigue buscando en la izquierda
            } else {
                s = mid + 1;  // Busca en la derecha
            }
        }
        return ans; // Devuelve el índice del primer elemento > key
    }
    public static void main(String[] args) {
        long t = in.nextLong();

        while(t-- > 0){
            int n = in.nextInt();
            long k = in.nextLong();

            long []a = new long[n+1];
            int []b = new int[n+1];
            for(int i=1; i<=n; ++i){
                int x = in.nextInt();
                b[i] = Math.max(b[i-1], x);
                a[i] = a[i-1]+x;
            }

/*             for(int i=0; i<=n; ++i){
                System.out.print(a[i] + " ");
            }
            System.out.println();

            for(int i=0; i<=n; ++i){
                System.out.print(b[i] + " ");
            }
            System.out.println();  */
            // System.out.println(a[upperBound(b, 0, n, 2)-1]);
            for(long i=0; i<k; ++i){
                int x = in.nextInt();
                int r = upperBound(b, 1, n+1, x);
                System.out.print(a[r-1]+" ");
            }
            System.out.println();
        }

        in.close();
    }
}