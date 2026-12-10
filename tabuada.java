import java.util.*;

public class tabuada {
 
  public static void main (String[] args){
    Scanner sc = new Scanner(System.in);

    int n = 5;

    for(int i = 1; n <= 100 && i <= 10; i++){
      System.out.println("5X"+i + "=" +(n*i) );


    }
    sc.close();
  }

}
