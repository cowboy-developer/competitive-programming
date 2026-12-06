import java.util.*;

public class BFence{
    
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        int ans = 1;
        int inf=Integer.MAX_VALUE;

        int [] a = new int[n+1];
        a[0]=0;

        for(int i=1; i<=n; ++i){
            a[i]=sc.nextInt()+a[i-1];
        }

        for(int i=k;i<=n;i++){ //Sliding window
            int h = a[i]-a[i-k];
            if(h<inf){
                inf=h;
                ans=i;
            }
        }
        ans=ans-k+1;//ans guarda el índice dónde se encontró el mínimo sliding
                    //ahora hay que restar el avance k y sumar uno para que no se empiece desde 0
        System.out.println(ans);

        sc.close();
    }
}

//Con List
/* 
import java.util.*;

public class BFence{
    
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        int ans = 1;
        int inf=Integer.MAX_VALUE;

        int [] a = new int[n+1];
        a[0]=0;

        for(int i=1; i<=n; ++i){
            a[i]=sc.nextInt()+a[i-1];
        }

        for(int i=k;i<=n;i++){ //Sliding window
            int h = a[i]-a[i-k];
            if(h<inf){
                inf=h;
                ans=i;
            }
        }
        ans=ans-k+1;//ans guarda el índice dónde se encontró el mínimo sliding
                    //ahora hay que restar el avance k y sumar uno para que no se empiece desde 0
        System.out.println(ans);

        sc.close();
    }
}
*/