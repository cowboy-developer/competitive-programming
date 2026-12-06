import java.util.*;

public class EArrangingTheSheep {
    static Scanner in = new Scanner(System.in);
    
    static void solve(){
        int n = in.nextInt();
        String s = in.next();

        List<Integer> pos = new ArrayList<>();        
        for(int i = 0; i<n; ++i)
            if(s.charAt(i)=='*') 
                pos.add(i);
        
        int ovejas = pos.size();
        if(ovejas==0){
            System.out.println(0);
            return;
        }
        
        int ovejaCentro = ovejas/2;
        long ans = 0;
        for(int i=0; i<ovejas; ++i){
            int destino = pos.get(ovejaCentro) + (i-ovejaCentro);
            ans+=Math.abs(pos.get(i) - destino);
        }
        System.out.println(ans);
    }

    public static void main(String[] args) {
        int t = in.nextInt();
        while(t-->0)
            solve();

        in.close();
    }
}