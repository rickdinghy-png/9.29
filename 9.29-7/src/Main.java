import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("first number: ");
        int num1 = scanner.nextInt();

        System.out.print("second number: ");
        int num2 = scanner.nextInt();

        System.out.print("third number: ");
        int num3 = scanner.nextInt();
        boolean result = (num1 + num2) == num3;
        System.out.println("answer: " + result);
    }}