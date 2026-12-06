import java.util.*;

public class DSameDifferences {
    static Scanner in = new Scanner(System.in);
    
    public static void main(String[] args) {
        int t = in.nextInt();

        while(t-- > 0){
            int n = in.nextInt();
            int[] freq = new int[n*2+1];

            for(int i=1; i<=n; ++i){
                int num = in.nextInt();
                int idx = (num-i)+n;
                ++freq[idx];    
            }

            for(int i = 0; i<=n*2; ++i){
                System.err.print(i + ", ");
            }
            System.out.println();

            for(int i = 0; i<=n*2; ++i){
                System.err.print(freq[i] + ", ");
            }
            System.out.println();

        }        

        in.close();
    }
}