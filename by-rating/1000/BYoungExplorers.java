import java.util.Scanner;
import java.lang.String;

public class BYoungExplorers{

    public static void main(String[] args){
        Scanner in=new Scanner(System.in);

        int n = in.nextInt();
        for(int i=0; i<n; ++i){
            int exps = in.nextInt();
            int []a = new int[exps+1]; //Array para guardar el número de ocurrencias de un mismo número
            int ans = 0;

            for(int j=0; j<exps; ++j){
                int e = in.nextInt();
                ++a[e];
            }

            int restantes = 0;
            for(int j=1; j<=exps; ++j){//Empezamos del número de experiencia más bajo para incrementar la cantidad de grupos.
                a[j] += restantes;//Sumar exploradores sin grupo de niveles previos
                ans += (a[j]/j);    //Formar la máxima cantidad de grupos de tamaño j
                restantes=a[j]%j;   //Guardar los sobrantes para el siguiente nivel.
            }
            System.out.println(ans);
        }

        in.close(); 
    }
}
/*
  Estrategia Greedy por conteo de frecuencias - Complejidad O(N):
  1. Agrupamos a los exploradores por nivel de inexperiencia en a[e].
  2. Recorremos de menor a mayor nivel (1 a exps) para formar grupos lo más 
     pequeños posible y maximizar el total.
  3. Arrastramos los exploradores 'sobrantes' de niveles anteriores al nivel j, 
     ya que sus requisitos de tamaño (<= j) se cumplen automáticamente al 
     integrarse en un grupo de tamaño j.
 */