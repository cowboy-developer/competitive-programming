import java.util.*;

public class DPlusMinusPermutation {
    static Scanner in = new Scanner(System.in);
    
    //gcd
    public static long gcd(long a, long b){
        while(b!=0){
            long temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a); //Asegura resultado positivo si hay entradas negativas
    }

    //Mínimo común múltiplo (LCM)
    public static long lcm(long a, long b){
        if(a==0 || b==0) 
            return 0;
        return Math.abs(a/gcd(a,b)*b);
    }



    public static void main(String[] args) {
        int t = in.nextInt();
        while(t-- > 0){
            long n, x, y;
            long a, b, c;
            n = in.nextLong();
            x = in.nextLong();
            y = in.nextLong();
            a = n/x;
            b = n/y;
            c = lcm(x, y);
            c=n/c;
            a-=c;
            b-=c;
            long ans = n*(n+1)/2 - (n-a)*(n-a+1)/2 - b*(b+1)/2;
            System.out.println(ans);
        }

        in.close();
    }
}


