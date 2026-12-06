import java.util.*;

public class ACheapTravel{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);

        int n = in.nextInt(), m = in.nextInt(), a = in.nextInt(), b = in.nextInt();

        int helper = Math.min(1,n%m)*b;//Si hay viajes sobrantes, aunque sea uno, multiplicarlo por el costo. Aquí no hay más o es uno o es 0.
        int one = n*a;
        int two = n/m*b+(n%m)*a;
        int three = n/m*b+helper;

        System.out.println(Math.min(one, Math.min(two,three)));

        in.close();
    }
}
