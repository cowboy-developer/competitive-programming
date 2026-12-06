import java.util.Scanner;
import java.lang.String;

public class AStringTask{

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String s=sc.next().toLowerCase();

        //Método dos
        s = s.replaceAll("[aeiouy]", "");
        for(char c : s.toCharArray())
            System.out.print("."+c);
        
        sc.close(); 
    }
}

/*
         //Método uno
        for(char c:s.toCharArray())//Convertir objeto a array de tipo char
            if("aeiouy".indexOf(c)==-1)//Solo si no se encuentra una vocal entonces se imprime el punto y las consonantes.
                System.out.print("."+c); 
*/
