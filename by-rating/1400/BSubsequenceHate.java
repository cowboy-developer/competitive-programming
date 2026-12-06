import java.util.*;

public class BSubsequenceHate {
    static Scanner in = new Scanner(System.in);
    
    static void solve(){
        String s = in.next();
        
        int zr=0, or=0;
        for(char c : s.toCharArray()){
            if(c=='1') or+=1;
            else zr+=1;
        }
        //111000101000
        //ones = 5, zeros = 7. 
        int ans = Math.min(zr, or);
        int zl = 0, ol = 0;
        for(char c : s.toCharArray()){
            if(c=='1'){
                --or;
                ++ol;
            }else{
                --zr;
                ++zl;
            }
            int cost01 = ol+zr;
            int cost10 = zl+or;
            ans = Math.min(ans, Math.min(cost01, cost10));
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


/*

📝 Apuntes: Técnicas para B. Subsequence Hate (Partición de Cadenas)

El objetivo del problema es transformar una cadena binaria en una de las dos formas válidas (000...111 o 111...000) con el mínimo de cambios, probando todos los puntos de corte posibles.

Técnica 1: Fuerza Bruta con Punteros (L y R) — \(O(n^2)\)

La técnica que usaste inicialmente.

¿Cómo funciona?

Colocas un punto de corte i y, en cada iteración, recorres explícitamente hacia atrás (L = i - 1 hasta 0) y hacia adelante (R = i hasta n - 1) para contar cuántos '0' y '1' hay en cada mitad.

Código base

java
int ans = Integer.MAX_VALUE;
for (int i = 0; i <= sz; i++) {
    int zerosLeft = 0, onesLeft = 0;
    for (int L = i - 1; L >= 0; L--) {
        if (s.charAt(L) == '0') zerosLeft++;
        else onesLeft++;
    }

    int zerosRight = 0, onesRight = 0;
    for (int R = i; R < sz; R++) {
        if (s.charAt(R) == '0') zerosRight++;
        else onesRight++;
    }

    int better = Math.min(onesLeft + zerosRight, zerosLeft + onesRight);
    ans = Math.min(ans, better);
}
Usa el código con precaución.
• Cuándo usarla: Cuando \(n \le 2,000\) y buscas una solución rápida de escribir sin riesgo de complicarte con memoria extra.

Técnica 2: Arreglos de Prefijos (Prefix Sums) — \(O(n)\) tiempo | \(O(n)\) espacio

El puente intermedio antes de llegar a la solución sin arreglos.

¿Cómo funciona?

Pre-calculas en un arreglo cuántos '0' (o '1') hay desde el inicio hasta cualquier índice i. Con eso, saber cuántos hay en cualquier tramo izquierdo o derecho se calcula con una simple resta en \(O(1)\), eliminando los bucles internos.

Código base

java
int n = s.length();
int[] prefZeros = new int[n + 1]; // prefZeros[i] = ceros en los primeros i caracteres

for (int i = 0; i < n; i++) {
    prefZeros[i + 1] = prefZeros[i] + (s.charAt(i) == '0' ? 1 : 0);
}

int totalZeros = prefZeros[n];
int totalOnes = n - totalZeros;
int ans = Integer.MAX_VALUE;

for (int i = 0; i <= n; i++) {
    int zerosLeft = prefZeros[i];
    int onesLeft = i - zerosLeft;
    
    int zerosRight = totalZeros - zerosLeft;
    int onesRight = totalOnes - onesLeft;

    int better = Math.min(onesLeft + zerosRight, zerosLeft + onesRight);
    ans = Math.min(ans, better);
}
Usa el código con precaución.
• Cuándo usarla: Cuando necesitas hacer múltiples consultas sobre rangos que no necesariamente van en orden secuencial, o cuando el problema exige \(O(n)\) y te resulta más visual tener los totales guardados en un arreglo.

Técnica 3: Barrido Lineal con Contadores Dinámicos — \(O(n)\) tiempo | \(O(1)\) espacio

La técnica óptima de programación competitiva.

¿Cómo funciona?

Cuentas el total de '0' y '1' una sola vez al principio (asumiendo que toda la cadena está a la derecha de la barra divisoria). Luego avanzas letra por letra, transfiriendo cada carácter de los contadores Right hacia los contadores Left.

Código base

java
int zerosRight = 0, onesRight = 0;
for (char c : s.toCharArray()) {
    if (c == '0') zerosRight++;
    else onesRight++;
}

int ans = Math.min(zerosRight, onesRight); // Corte antes del primer carácter (| s)
int zerosLeft = 0, onesLeft = 0;

for (char c : s.toCharArray()) {
    if (c == '0') {
        zerosLeft++;
        zerosRight--;
    } else {
        onesLeft++;
        onesRight--;
    }
    ans = Math.min(ans, Math.min(onesLeft + zerosRight, zerosLeft + onesRight));
}
Usa el código con precaución.
• Cuándo usarla: Siempre que el corte avance secuencialmente de izquierda a derecha. Es la más rápida, limpia y ahorra memoria.

📊 Comparativa de las 3 Técnicas


Técnica	Tiempo	Memoria Extra	Ventaja Principal
1. Punteros L y R	\(O(n^2)\)	\(O(1)\)	Muy intuitiva; cero pre-cálculo.
2. Prefix Sums	\(O(n)\)	\(O(n)\)	Permite consultar cualquier corte sin depender del anterior.
3. Contadores Dinámicos	\(O(n)\)	\(O(1)\)	Óptima en velocidad y memoria; código mínimo.

*/