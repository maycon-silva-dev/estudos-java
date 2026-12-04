import java.util.*;

public class Maior {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Me informe a nota: ");
        int n = sc.nextInt();

        while (n < 0 || n > 10){
            System.out.print("Nota inválida. Informe novamente a nota: ");
            n = sc.nextInt();
        }
        if(n >= 7){
            System.out.println("Aprovado!");
        } else if(n >= 5 ){
            System.out.println("Recuperação!");
        } else{
            System.out.println("Reprovado!");
        }
    }
}