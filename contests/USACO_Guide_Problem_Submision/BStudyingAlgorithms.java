import java.util.*;

public class BStudyingAlgorithms {
    static Scanner in = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n, x;
        n = in.nextInt();
        x = in.nextInt();
        int [] a = new int[n];
        for(int i=0; i<n; ++i)
            a[i] = in.nextInt();

        Arrays.sort(a);
        int ans = 0;
        for(int i=0; i<n && a[i]<=x; ++i){
            ++ans;
            x-=a[i];
        }
        System.out.println(ans);

        in.close();
    }
}