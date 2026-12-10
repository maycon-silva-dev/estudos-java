import java.util.*;

public class ValidarDeposito {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite o valor que quer depositar: ");
    int n = sc.nextInt();

    while (n<=0) {
      System.out.print("valor inválido. informe novamente o valor que você queira depositar: ");
      n = sc.nextInt();
    }
    System.out.println("você depositou: " + n);
    
    sc.close();
  }
}
