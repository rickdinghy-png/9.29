import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("first double: ");
        double num1 = scanner.nextDouble();
        System.out.print("second double: ");
        double num2 = scanner.nextDouble();
        boolean result = (num1 > 0 && num1 < 1) && (num2 > 0 && num2 < 1);
        System.out.println("answer: " + result);
    }}