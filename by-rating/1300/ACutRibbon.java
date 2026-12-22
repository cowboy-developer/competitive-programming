import java.util.*;

public class ACutRibbon {
    static Scanner in = new Scanner(System.in);
    public static void main(String[] args) {
        bottomUp();
    }
    
    static void bottomUp(){
        int n = in.nextInt();
        int [] cuts = new int[3];

        for(int i=0; i<3; ++i)
            cuts[i] = in.nextInt();

        int[] dp = new int[n + 1];

        int NEG_INF = (int) -1e9;// -1e9 es el estándar en CP: suficientemente bajo para invalidar estados y seguro ante desbordamientos al sumar 1.
        Arrays.fill(dp, NEG_INF);//Método para llenar un array tradicional, de cierto dato.
        
        dp[0] = 0;//Caso base
        
        for(int i=1; i<=n; i++)
            for(int len : cuts)
                if(i>=len && dp[i-len] != NEG_INF)//Si alguno de los tamaños de cortes puede dividir a i y si se puede partir de un corte anterior
                    dp[i] = Math.max(dp[i], dp[i-len]+1);//Entonces actualizamos        
        
        System.out.println(dp[n]);

        in.close();
    }
    
    //Enfoque fuerza bruta
    /*
    Idea central: reducir una ecuación lineal diofántica de tres variables (ax + by + cz = n) a dos
    bucles anidados fijando i=ax y j=by, despejando z = (n-i-j)/c
    */
    static void bruteForce(){
        int n = in.nextInt();
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        int ans = 0;
        for(int x=0; x<=n; x+=a)//x es el total de números a utilizados al igual que y
            for(int y=0; x + y <= n; y+=b){//La condición evita iteraciones innecesarias donde resto sería negátivo, garantizando que siempre sea >= 0.
                int resto = n-x-y;
                if(resto%c==0){//Si fue divisible entre c
                    int z = resto/c;
                    ans=Math.max(ans, (x/a) + (y/b) + z );
                }//El max entre lo que tenemos y el total de x's y y's 
            }
        
        System.out.println(ans);

        in.close();
    }
}


/*Enfoque Top Down
public class Main {

    static void topDown(){
    static int a, b, c;
    static int[] memo;
    static final int INF_NEG = -1_000_000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        
        memo = new int[n + 1];
        Arrays.fill(memo, -1); // -1 indica que el estado aún no se ha calculado
        
        System.out.println(solve(n));
    }
}
    static int solve(int rem) {
        // Caso base 1: longitud exacta alcanzada
        if (rem == 0) {
            return 0;
        }
        // Caso base 2: nos pasamos de la longitud del listón
        if (rem < 0) {
            return INF_NEG;
        }
        // Si ya calculamos este estado, devolvemos el resultado guardado
        if (memo[rem] != -1) {
            return memo[rem];
        }
        
        // Probamos cortar una pieza de longitud a, b o c y nos quedamos con el mejor
        int opA = 1 + solve(rem - a);
        int opB = 1 + solve(rem - b);
        int opC = 1 + solve(rem - c);
        
        return memo[rem] = Math.max(opA, Math.max(opB, opC));
    }
}

*/