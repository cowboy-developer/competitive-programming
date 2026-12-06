import java.util.*;

public class ADominoString {
    static Scanner in = new Scanner(System.in);
    
    public static void main(String[] args) {
        int t = in.nextInt();
        while(t-- >0){
            int n = in.nextInt();
            String s = in.next();

            int ans = 1;
            for (int i = 1; i < n; i++) {
                if(s.charAt(i) == s.charAt(0))
                    ans++;
                else 
                    break;
                
            }
            System.out.println(ans);
        }

        in.close();
    }
}