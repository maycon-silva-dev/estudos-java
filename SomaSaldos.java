import java.util.*;

public class SomaSaldos {
  public static void main (String[] args){
    Scanner sc = new Scanner(System.in);

    double[] saldo = new double[5];
      saldo[0] = 50.45;
      saldo[1] = 34.00;
      saldo[2] = 21.09;
      saldo[3] = 53.09;
      saldo[4] = 57.09;
    
    double soma = 0;

    for(int i = 0; i < saldo.length; i++){
    soma = soma + saldo[i];
    }

    double total = soma / saldo.length;

    System.out.println("o valor do total do saldo é de: " +soma+ " a média é de: "+total);


    sc.close();
  }

}
