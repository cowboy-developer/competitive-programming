import java.util.*;

public class BKuriyamaMiraiSStones {
    static Scanner in = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = in.nextInt();
        List <Long> a = new ArrayList<Long>(n+1);
        a.add(0L);
    
        for(int i=1; i<=n; ++i) a.add(in.nextLong());
        
        List <Long> b = new ArrayList<>(a);
        Collections.sort(b);
        for(int i=1; i<=n; ++i) a.set(i, a.get(i)+a.get(i-1));
        for(int i=1; i<=n; ++i) b.set(i, b.get(i)+b.get(i-1));

/*         for(int x : a)
            System.out.print(x +", ");
        System.out.println();
        for(int x : b)
            System.out.print(x +", ");
        System.out.println(); */
        
        int m = in.nextInt();
        for(int i=0; i<m; ++i){
            int q, l, r;
            q=in.nextInt();
            l=in.nextInt();
            r=in.nextInt();
            long ans1 = a.get(r)-a.get(l-1);
            long ans2 = b.get(r)-b.get(l-1);
            System.out.println(q==1?ans1:ans2);
        }

        in.close();
    }
}