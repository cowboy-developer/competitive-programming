import java.io.*;
import java.util.*;

public class BPleasantPairs {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        int t = Integer.parseInt(br.readLine().trim());

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            // pos[val] guarda el índice original (1-based) del número 'val'
            int[] pos = new int[2 * n + 1];

            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 1; i <= n; i++) {
                int val = Integer.parseInt(st.nextToken());
                pos[val] = i;
            }

            long ans = 0;
            // Iteramos sobre los posibles valores x = a_i
            for (long i = 1; i * i < 2L * n; i++) {// i*i delimita el punto dónde ya no es posible encontrar valores que cumplan con las condiciones. Se hacen raíz cuadrada de operaciones
                if (pos[(int) i] == 0) continue; // El valor x no está en el arreglo

                // Iteramos sobre los posibles valores y = a_j (con y > x)
                for (long j = i + 1; i * j < 2L * n; j++) {
                    if (pos[(int) j] == 0) continue; // El valor y no está en el arreglo

                    if (i * j == pos[(int) i] + pos[(int) j]) {
                        ans++;
                    }
                }
            }
            out.append(ans).append('\n');
        }
        System.out.print(out);
    }
}



/*import java.util.*;

public class BPleasantPairs {
    static Scanner in = new Scanner(System.in);
    
    static class Pair implements Comparable<Pair> {
    int val, idx;

    Pair(int val, int idx) {
        this.val = val;
        this.idx = idx;
    }

    @Override
    public int compareTo(Pair otro) {
        return Integer.compare(this.val, otro.val);
    }
}
    public static void main(String[] args) {
        int t = in.nextInt();
        while(t-- > 0){
            int n = in.nextInt();
            Pair[] pares = new Pair[n];

            for(int i=0; i<n; ++i){ 
                pares[i] = new Pair(in.nextInt(), i+1);
            }
            Arrays.sort(pares);

            long ans = 0;
            for(int i=0; i<n-1; ++i){
                if (1L * pares[i].val * pares[i + 1].val > 2L * n - 1) 
                   break;
    
                for(int j=i+1; j<n; ++j){
                    long a = pares[i].val, b = pares[j].val, c = pares[i].idx, d = pares[j].idx;
                    if(a*b>n*2l-1)
                        break;
                    if(a*b==c+d)
                        ++ans;
                }
            }
            System.out.println(ans);
        }

        in.close();
    }
}*/