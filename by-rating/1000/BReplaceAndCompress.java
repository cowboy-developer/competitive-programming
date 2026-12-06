import java.util.Scanner;
import java.lang.String;

public class BReplaceAndCompress {
    public static void main(String []args){
        Scanner scn = new Scanner(System.in);
        int t = scn.nextInt();
        
        while(t-- > 0){
            String s = scn.next();
            int ans = 1, f1=0, f2=0;
            
            for(int i=1; i<s.length()-1; ++i){
                if( s.charAt(i-1)==s.charAt(i)  &&//"000", "111" 
                    s.charAt(i)==s.charAt(i+1)  )
                    f1=1;
                else if(s.charAt(i-1)==s.charAt(i+1)  && //"101", "010"
                    s.charAt(i)!=s.charAt(i+1))
                    f2=1;
            }

            System.out.println(ans+f1+f2);
        }
        scn.close();
    }
}