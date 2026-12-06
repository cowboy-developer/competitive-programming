import java.util.*;

public class CLessOrEqual {
    static Scanner in = new Scanner(System.in);
    

    public static void main(String[] args) {
        int n, k;
        n=in.nextInt(); k=in.nextInt(); 
        int []a = new int[n];

        for(int i=0; i<n; ++i)
            a[i] = in.nextInt();

        Arrays.sort(a);

        System.out.println(k==0 
                                ?(a[0]==1
                                    ? -1
                                    : 1) 
                                :(k<n && a[k]==a[k-1] 
                                    ? -1 
                                    : a[k-1]));

        in.close();
    }
    //si k = 0 y el n menor es 1 imposible
    //si k = 0 y el n menor es > 1 entonces sí existe x=1 que hace 0 elementos menores al elemento más pequeño a[0]
    //Si hay varios iguales y me piden cortar a la mitad de una secuencia de iguales imposible porque toda esa secuencia cumple la condición excediento el límite k
    //La respuesta después de estas previas es siempre imprimir a[k-1] el correspondiente a kada n partiendo del índice 0
}