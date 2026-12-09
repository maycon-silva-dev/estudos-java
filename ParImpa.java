import java.util.Scanner;

public class ParImpa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        System.out.print("Digite o número: ");
        int n = sc.nextInt();

        if( n % 2 ==0){

        System.out.println("É Par");
        } else {
            System.out.println("É impar");
        }
        System.out.println("fim.");

        sc.close();
    }

}