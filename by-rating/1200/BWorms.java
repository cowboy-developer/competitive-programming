import java.util.Scanner;

public class BWorms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        // Arreglo donde pileOfWorm[x] guarda directamente el montón del gusano x
        int[] pileOfWorm = new int[1000005];
        int currentWorm = 1;
        
        for (int pile = 1; pile <= n; pile++) {
            int count = sc.nextInt();
            for (int k = 0; k < count; k++) {
                pileOfWorm[currentWorm++] = pile;
            }
        }
        
        int m = sc.nextInt();
        while (m-- > 0) {
            int q = sc.nextInt();
            System.out.println(pileOfWorm[q]);
        }
    }
}



/* import java.util.*;

public class BWorms {
    
    static class DSU {
        int V; // Total de nodos
        int[] parent; // Guardar el líder de cada conjunto
        int[] rank; // Guardar el tamaño del conjunto al que pertenece cada nodo

        public DSU(int V) {
            this.V = V;
            parent = new int[V]; // Asignación dinámica en Java
            rank = new int[V];

            for (int i = 0; i < V; ++i) {
                parent[i] = i; // Al principio cada nodo es su propio líder
                rank[i] = 1; // Y cada nodo es un conjunto por separado de tamaño 1
            }
        }

        // Path compression
        int find(int node) {
            if (parent[node] == node) // Una vez encontrado el líder supremo
                return node; // retornarlo
            return parent[node] = find(parent[node]); // Conectar directamente todos los líderes al líder supremo
        }

        // Union by size (usando el arreglo rank)
        void Union(int x, int y) {
            int s1 = find(x); // Líderes supremos de cada conjunto
            int s2 = find(y);

            if (s1 != s2) { // Si pertenecen a diferente conjunto
                if (rank[s1] > rank[s2]) { // Revisar cuál es el conjunto mayor
                    // En Java no existe swap() nativo para primitivos, lo hacemos con una variable temporal
                    int temp = s1;
                    s1 = s2;
                    s2 = temp;
                }

                parent[s1] = s2; // Actualizar líder supremo
                rank[s2] += rank[s1]; // Actualizar tamaño del conjunto
            }
        }

        void mostrarParent() {
            for (int i = 0; i < V; ++i)
                System.out.print(parent[i] + " ");
            System.out.println();
        }

        // Agregado porque lo llamabas en el main
        void mostrarRank() {
            for (int i = 0; i < V; ++i)
                System.out.print(rank[i] + " ");
            System.out.println();
        }

        boolean cycle(int x, int y) {
            return find(x) == find(y);
        }

        // Tamaño del conjunto al que pertenece x
        int setSize(int x) {
            return rank[find(x)]; // find() por si hubiese quedado algún nodo alejado del líder supremo
        }
        
        // Nota: En Java no existe destructor (~DSU), el Garbage Collector libera la memoria automáticamente.
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] array = new int[n+1];
        int sum = 0;

        for(int i=0; i<n; ++i){
            int a = in.nextInt();
            array[i]+=a;
            if(i>0)
                array[i] += array[i-1];
        }
        sum=array[n-1];
        DSU graph = new DSU(sum+1);

        int j=1;
        for(int i=0; i<n; ++i){

            while(j<=array[i]){
                graph.parent[j]= i+1;
                //System.out.println((i+1) + ", " + j);
                ++j;
            }
        }
       
        int m = in.nextInt();

        for(int i = 0; i<m; ++i){
            int q = in.nextInt();
            System.out.println(graph.parent[q]);
        }

    }
} */