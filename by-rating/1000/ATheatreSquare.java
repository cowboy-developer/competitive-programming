import java.util.Scanner;

public class ATheatreSquare{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        long m, n, a;

        n = sc.nextLong();
        m = sc.nextLong();
        a = sc.nextLong();
        
        //top de una división => (x+y-1)/y
        long largo = (n+a-1)/a;
        long ancho = (m+a-1)/a;

        System.out.println(largo*ancho);
 
        sc.close();
    }
}