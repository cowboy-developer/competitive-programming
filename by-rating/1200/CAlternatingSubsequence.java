import java.util.*;

public class CAlternatingSubsequence {
    static Scanner in = new Scanner(System.in);
    
    public static void main(String[] args) {
        int t = in.nextInt();
        while(t-- > 0){
            int n = in.nextInt();
            int [] a = new int[n];
            boolean [] b = new boolean[n];
            for(int i=0; i<n; ++i){
                a[i] = in.nextInt();
                b[i] = a[i]>0;
            }

            long sum=0, mInf = Integer.MIN_VALUE, nM=mInf;
            for(int i=0; i<n-1; ++i){
                nM = Math.max(nM, a[i]);
                if(b[i]!=b[i+1]){
                    sum+=nM;
                    nM=mInf;
                }
            }
            nM = Math.max(nM, a[n-1]);
            sum+=nM;
            System.out.println(sum);
        }
        in.close();
    }
}