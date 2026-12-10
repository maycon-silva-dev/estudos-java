import java.util.*;

public class idade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.println("Digite a sua idade: ");
        int idade = sc.nextInt();

        if (idade < 0){
            System.out.println("Idade inválida");
            } else if (idade >= 0 && idade <= 11){
                System.out.println("criança");
            } else if (idade >= 12 && idade <= 17){
                System.out.println("adolescente");
            } else if (idade >= 18 && idade <= 59){
                System.out.println("adulto");
            } else if (idade >= 60){
                System.out.println("idoso");
            }
        sc.close();
    }
}