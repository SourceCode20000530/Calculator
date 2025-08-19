import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Calculation calc = new Calculation();
    
    Scanner scanner = new Scanner(System.in);
    String text;
    text = scanner.nextLine();
    scanner.close();

    String[] format_text = text.split(" ");

    calc.check_format_text(format_text);
       System.out.println(calc.calculate(format_text));
    
  }  
}