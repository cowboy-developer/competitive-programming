import java.util.*;

public class BKosharyIi {
    static Scanner in = new Scanner(System.in);
 
    static void solve(){
        long x = in.nextLong();
        long k = in.nextLong();
        long a = (k/2+k%2);
        long b = k/2*2;
        long min = a+b, max = a*3 + b;
        if(x>=min && x<=max)
            System.out.println("YES");
        else
            System.out.println("NO");
    }
    public static void main(String[] args) {
        long t = in.nextLong();
        while(t-- > 0)
            solve();

        in.close();
    }
}