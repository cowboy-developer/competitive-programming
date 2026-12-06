import java.util.*;

public class BBooks {
    static Scanner in = new Scanner(System.in);
    
    static void solve(){
        int n = in.nextInt();
        int k = in.nextInt();
        int [] a = new int[n];

        for(int i=0; i<n; ++i)
            a[i]=in.nextInt();

        int L, R, cs, mxL;
        L=R=cs=mxL=0;
        while(R<n){//Avanzar hacia la derecha
            cs+=a[R];
            ++R;
            while(cs>k){//Acercarse de la izquierda a la derecha
                cs-=a[L];
                ++L;
            }
            mxL=Math.max(mxL, R-L);
        }
        System.out.println(mxL);
    }

    public static void main(String[] args) {
        solve();    

        in.close();
    }
}