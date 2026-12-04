import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.print("Digite o número: ");
        int n = scanner.nextInt();

        if( n % 2 ==0){

        System.out.println("É Par");
        } else {
            System.out.println("É impar");
        }
        System.out.println("fim.");

       
    }

}