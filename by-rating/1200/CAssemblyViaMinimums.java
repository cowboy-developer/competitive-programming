import java.util.*;

public class CAssemblyViaMinimums {
    static Scanner in = new Scanner(System.in);
    
    public static void main(String[] args) {
        int t = in.nextInt();
        while(t-- > 0){
            int n = in.nextInt();
            int arraySize = n*(n-1)/2;
            int[] b = new int[arraySize]; 
            
            for(int i=0; i<arraySize; ++i){ 
                b[i] = in.nextInt();
            }

            Arrays.sort(b);

            int idx=0;
            for(int jump = n-1; jump>=1; --jump){
                System.out.print(b[idx] + " ");
                idx+=jump;
            }
            System.out.println(b[arraySize-1]);
        }
        
        in.close();
    }
}
