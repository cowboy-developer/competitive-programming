import java.util.*;

public class ALaptops{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        for(int i=0;i<n;++i)
            if(in.nextInt()!=in.nextInt()){
                System.out.println("Happy Alex");
                return;
            }


        System.out.println("Poor Alex");

        in.close();
    }

}

// Como precios y calidades son permutaciones de 1 a n, la única forma de que el orden de calidad coincida con el de precio es que cada laptop tenga precio == calidad. 
// Si una sola cumple precio != calidad, garantiza que existe otra más barata y mejor → "Happy Alex".
