import java.util.*;

public class AChewbaccaAndNumber {
    static Scanner in = new Scanner(System.in);
    
    public static void main(String[] args) {
        String n = in.next();
        String ans = "";

        for(int i=0; i<n.length();++i){
            char toAdd=n.charAt(i);
            int num = toAdd-'0';//Convertir a entero

            if(i==0 && num==9){//Si el número es el primero y se va a cambiar a 0, entonces avanzamos
                ans+=toAdd;
                continue;
            }
            if(9-num<num)
                toAdd=(char)(9-num + '0');
            
            ans+=toAdd;
        }           

        System.out.println(ans);
        in.close();
    }
}
/*
Convertir caracter a números enteros
    -> character-'0'  <--->    char (character+'0')
    -> Character.getNumericValue(c)      <-->  char c2 = Character.forDigit(numero, 10) //10 es la base
    -> Integer.parseInt(String.valueOf(c))


    int número = Integer.parseInt(texto);
    String texto1 = String.valueOf(numero)
    String texto2 = Integer.toString(numero)
*/