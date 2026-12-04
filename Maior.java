import java.util.*;

public class Maior{
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe o primeiro número: ");
        int a = sc.nextInt();

        System.out.print("Informe o primeiro número: ");
        int b = sc.nextInt();

        System.out.print("Informe o primeiro número: ");
        int c = sc.nextInt();

        if(a>=b && a>=c)
        {
            System.out.println("O  número maior é: "+ a);
        } 
        else if (b>=a && b>=c)
        {
            System.out.println("O número maior é: " + b);
        } 
        else{
            System.out.println("O número maior é: " + c);
        }

    }
}