import java.util.*;

public class CLcsOnPermutations {
    static Scanner in = new Scanner(System.in);

    static int LIS(int a[], int b[]){
        int n = a.length;
        int [] pos = new int[n+1];// +1 porque los valores van de 1 a n
        int [] c = new int[n];

        //Fase 1: guardar posiciones de 'a'
        for(int i=0; i<n; ++i){
            pos[a[i]]=i;
        }
        //Fasee 2: traducir 'b' usando 'pos'
        for(int i=0; i<n; ++i){
            c[i] = pos[b[i]];
        }
        //Fase 3: LIS con tails y búsqueda binaria
        int [] tails = new int[n];
        int len = 0;//Tamaño actual de tails
        
        for(int x:c){//Busca 'x' solo en la parte activa de tails: [0, len)
            int idx = Arrays.binarySearch(tails, 0, len, x);

            //Si no lo encuentra, binarySeach devuelve: -(punto_de_insercion) - 1
            //Esta fórmula recupera el índice exacto del primer elemento >= x
            if(idx<0)
                idx = -(idx+1);

            tails[idx] = x;

            //Si se encuentra al final, la subsecuencia más larga creció en 1
            if(idx==len)
                ++len;
        }

        return len;
    }

    public static void main(String[] args) {
        int n = in.nextInt();
        int [] a = new int[n];
        int [] b = new int[n];

        for(int i=0; i<n; ++i) a[i] = in.nextInt(); 
        for(int i=0; i<n; ++i) b[i] = in.nextInt();

        System.out.println(LIS(a, b));

        in.close();
    }
}