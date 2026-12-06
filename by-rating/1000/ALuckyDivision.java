import java.util.*;

public class ALuckyDivision{//Probar todos los lucky numbers. Todos los posbiles números desde 4 hasta alguno menos a 1,000
    public static int [] arr = {4,7,44,77,74,47,444,447,474,744,477,747,774,777};

    

    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        
        boolean flag = false;
        for(int i=0; i<arr.length; ++i){
            if(n%arr[i]==0){
                flag = true;
                break;
            }
        }

        System.out.println(flag?"YES":"NO");

        sc.close();
    }
}