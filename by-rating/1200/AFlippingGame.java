import java.util.*;

public class AFlippingGame {
    static Scanner in = new Scanner(System.in);
    
    public static void main(String[] args) {
        int n = in.nextInt();
        List<Integer> a = new ArrayList<Integer>(n);
        int ones = 0;

        for(int i=0;i<n; ++i){
            int num = in.nextInt();
            ones += (num==1?1:0);
            a.add(num);
        }

        if(ones==n){
            System.out.println(ones-1);//Si todos son unos se debe hacer por lo menos una operación
            return;
        }

        int max = 0, sum = 0, i = 0, j = 0;
        while(j<n){

            sum+=(a.get(j)==0?1:-1);
            ++j;
            
            max = Math.max(max, sum); 
            if(sum<=0){
                i=j;
                sum=0;
            }
        }
        System.out.println(ones+max);

        in.close();
    }
}