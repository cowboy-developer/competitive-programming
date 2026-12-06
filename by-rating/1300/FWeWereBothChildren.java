import java.util.*;

public class FWeWereBothChildren {
    static Scanner in = new Scanner(System.in);
    
    static void solve(){
        int n = in.nextInt();
        int[] freq = new int[n+1];

        for(int i=0; i<n; ++i){
            int num = in.nextInt();
            if(num<=n)
                ++freq[num];
        }

        int[] trampas = new int[n+1];
        for(int i=1; i<=n; ++i){
            if(freq[i]==0)
                continue;
            for(int j=i; j<=n; j+=i)
                trampas[j]+=freq[i];
            
        }

        int nMax=0;
        for(int x: trampas)
            nMax=Math.max(x, nMax);
        System.out.println(nMax);
    }

    public static void main(String[] args) {
        int t = in.nextInt();
        while(t-- > 0)
            solve();

        in.close();
    }
}

/* 

Solución 1: Búsqueda de divisores

• ¿Cómo funciona? Se evalúa cada posición \(i\) de \(n\) hacia \(2\). Para cada \(i\), se buscan todos sus divisores \(j\) hasta \(\sqrt{i}\) y se suman las frecuencias de \(j\) y de \(i/j\). Al final se suma la frecuencia de 1 (ya que 1 divide a todas las posiciones).
• Complejidad: Tiempo \(O(n \sqrt{n})\) | Espacio \(O(n)\).
• Puntos clave y errores a evitar:
	• Evitar duplicados en cuadrados perfectos: Si \(j \cdot j == i\) (ej. \(i = 4, j = 2\)), sumar solo una vez freq[j].
	• No contar doble el 1: Si sumas freq[1] al final fuera del ciclo, el bucle principal debe detenerse en i > 1 (no en i > 0).
	• Inicialización en Java: Si usas List, inicializar con Collections.nCopies(n + 1, 0) para evitar IndexOutOfBoundsException.

Solución 2: Criba de múltiplos (Enfoque óptimo)

• ¿Cómo funciona? En lugar de preguntar "¿qué ranas caen en esta posición?", se pregunta "¿en qué posiciones cae cada tipo de rana?". Para cada salto \(s \in [1, n]\) con frecuencia \(>0\), se recorren todos sus múltiplos (pos += s) sumando freq[s] en un arreglo de posiciones.
• Complejidad: Tiempo \(O(n \log n)\) (por la serie armónica \(n/1 + n/2 + \dots + n/n\)) | Espacio \(O(n)\).
• Puntos clave y ventajas:
	• Más rápida: Evita calcular raíces cuadradas y divisiones/módulos (%), reduciendo el riesgo de Time Limit Exceeded (TLE) en Java.
	• Sin casos borde con el 1: Al empezar el ciclo en salto = 1, sus múltiplos (1, 2, 3...) se rellenan naturalmente sin necesidad de sumarlo aparte al final.
	• Uso de int[]: Preferir arreglos primitivos sobre ArrayList<Integer> evita el autoboxing y mejora drásticamente el rendimiento.
*/



    /* 
    static void solve(){//Busqueda de divisores
        int n = in.nextInt();
        List<Integer> a = new ArrayList<>(Collections.nCopies(n+1, 0));

        for(int i=0; i<n; ++i){
            int num = in.nextInt();
            if(num<=n)
                a.set(num, a.get(num)+1);
        }     
        int maxSum = 0;
        for(int i=n; i>1; --i){
            int cnt = a.get(i);
            for(int j=2; j*j<=i; ++j){
                if(i%j==0){
                    cnt+=a.get(j)+a.get(i/j);
                    if(j*j==i)//Sí es raíz exacta habrá duplicados
                        cnt-=a.get(j);//Eliminar uno
                }
            }
            maxSum = Math.max(maxSum, cnt);
        }
        maxSum += a.get(1);
        System.out.println(maxSum);
    }*/