import java.util.*;

public class pnz {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        System.out.print("Digite o seu número: ");
        int a = sc.nextInt();

         if( a < 0)
        {
            System.out.println("Seu número é negativo.");
        } 
        else if ( a == 0)
        {
            System.out.println("Seu número é igual a zero.");
        } 
        else 
        {
            System.out.println("Seu número é positivo.");
        }
        
    }
}