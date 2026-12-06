import java.util.*;

public class BBersuBall {
    static Scanner in = new Scanner(System.in);
    
    static int solve(int []a, int []b){
        int ans = 0;
        int i=0,j=0;
        while(i<a.length && j<b.length){
            
            int diff = a[i]-b[j]; 
            //System.out.println(i + ", " + j + ", " + ", " + diff + ", " +  ans);
            if( (diff >= -1) && (diff <= 1) ){
                ++ans; ++i; ++j;
            }else{
                if(b[j]<a[i]) ++j;
                else ++i;
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        int n = in.nextInt();
        int []boys = new int[n];
        for(int i=0; i<n; ++i)
            boys[i]=in.nextInt();
        
        int m = in.nextInt();
        int []girls = new int[m];
        for(int i=0; i<m; ++i)
            girls[i]=in.nextInt();

        Arrays.sort(boys);
        Arrays.sort(girls);

        System.out.println(solve(boys, girls));


        in.close();
    }
}