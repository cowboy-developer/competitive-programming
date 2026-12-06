import java.util.*;

public class BVanyaAndLanterns{

    public static void main(String [] args){
        Scanner in = new Scanner(System.in);

        int n, l;
        n = in.nextInt(); l = in.nextInt();
        int [] a = new int[n];

        for(int i=0; i<n; ++i)
            a[i]=in.nextInt();

        Arrays.sort(a);        

        int firstOne = a[0]-0;  
        int lastOne = l-a[n-1];

        double ans = -1;

        for(int i=0; i<n-1; ++i){
            if(ans<a[i+1]-a[i])
                ans = a[i+1]-a[i];
        }

        ans/=2;
        ans = Math.max(ans, Math.max(lastOne, firstOne));

        System.out.printf("%.10f%n", ans);

        in.close();
    }
}