import java.util.*;

public class DStaticRangeQueries {
    static Scanner in = new Scanner(System.in);
    
    public static void main(String[] args) {
        int N = in.nextInt();
        int Q = in.nextInt();

/*1. Guardar la entrada (Offline)
Como primero debes juntar todos los bordes antes de procesar, 
guarda los N updates y las Q queries en arreglos paralelos (tamaño N y Q), 
y mete cada l y r en un arreglo rawCoords de tamaño 2 * (N + Q).
*/
        long [] updL = new long[N], updR = new long[N], updV = new long[N];
        long [] rawCoords = new long[2 * (N+Q)];//Es la línea de coordenadas (l's y r's).
        int ptr = 0;//Para que vaya moviendo la posición de la línea de coordenadas

        for(int i=0; i<N; ++i){
            updL[i] = in.nextLong();
            updR[i] = in.nextLong();
            updV[i] = in.nextLong();
            rawCoords[ptr++] = updL[i];
            rawCoords[ptr++] = updR[i];
        }

        long [] qryL = new long[Q], qryR = new long[Q];

        for(int i=0; i<Q; ++i){
            qryL[i] = in.nextLong();
            qryR[i] = in.nextLong();
            rawCoords[ptr++] = qryL[i];
            rawCoords[ptr++] = qryR[i];
        }
/* 2. Ordenar y quitar duplicados (Arrays.sort)
Ordena rawCoords y construye el diccionario coords de tamaño m (el número de puntos únicos).*/
        Arrays.sort(rawCoords);

        int m = 0;
        for(int i=0; i<rawCoords.length; ++i){
            if(i==0 || rawCoords[i] != rawCoords[i-1]){//Eliminar duplicados
                rawCoords[m++] = rawCoords[i];//Se guardan en el mismo contenedor
            }
        }
        long [] coords = Arrays.copyOf(rawCoords, m);//Separar contenedor con solo elementos diferentes

/*3. Mapear a IDs y llenar el Difference Array (Arrays.binarySearch)
Como todos los l y r fueron insertados en coords, 
Arrays.binarySearch(coords, valor) siempre te devolverá el índice exacto (0 a m - 1).
*/
        long [] diff = new long[m];
        for(int i=0; i<N; ++i){
            int idL = Arrays.binarySearch(coords, updL[i]);
            int idR = Arrays.binarySearch(coords, updR[i]);
            diff[idL]+=updV[i];
            diff[idR]-=updV[i];            
        }
/* 
4. Reconstruir valores y construir el Prefix Sum ponderado
Aquí convertimos los cambios en valores de bloque (val) y 
cada bloque en su suma real multiplicando por el ancho 
coords[i + 1] - coords[i].
*/
        long[] pref = new long[m];
        long currentVal = 0;

        for (int i = 0; i < m - 1; i++) {
            currentVal += diff[i]; // Valor que se acumula de acuerdo a celda en diff[i]
            long width = coords[i + 1] - coords[i];//El tamaño del bloque
            pref[i + 1] = pref[i] + (currentVal * width);//Lo que llevamos anteriormente más el tamaño del bloque por el valor que se suma en total
        }
/*
5. Responder las Q queries
Para cada consulta (qryL[i], qryR[i]), traduces ambos extremos con Arrays.binarySearch y restas en pref.      
*/
        for(int i=0; i<Q; ++i){
            int idL = Arrays.binarySearch(coords, qryL[i]);
            int idR = Arrays.binarySearch(coords, qryR[i]);
            System.out.println(pref[idR] - pref[idL]);
        }
        in.close();
    }
}