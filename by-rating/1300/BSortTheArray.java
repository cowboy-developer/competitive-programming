import java.util.*;

public class BSortTheArray {
    static Scanner in = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = in.nextInt();
        int []a = new int[n];
            
        for(int x=0; x<n; ++x)
            a[x] = in.nextInt();

        // 1. Encontrar el inicio del primer segmento decreciente
        int inicio = 0;
        while(inicio+1 < n && a[inicio] < a[inicio + 1]) {
            inicio++;
        }

        // Si ya está completamente ordenado
        if(inicio == n - 1){
            System.out.println("yes");
            System.out.println("1 1");
            return;
        }

        // 2. Encontrar el final de ese segmento decreciente
        int fin = inicio;
        while (fin+1 < n && a[fin]>a[fin+1])
            fin++;

        // 3. Invertir el segmento [inicio, fin]
        int izq = inicio, der = fin;
        while(izq < der){
            int temp = a[izq];
            a[izq] = a[der];
            a[der] = temp;
            izq++;
            der--;
        }

        // 4. Verificar si todo el arreglo quedó ordenado
        for(int i = 0; i + 1 < n; i++) {
            if(a[i]>a[i+1]) {
                System.out.println("no");
                return;
            }
        }

        // Imprimir respuesta en base 1
        System.out.println("yes");
        System.out.println((inicio + 1) + " " + (fin + 1));

        in.close();
    }
}