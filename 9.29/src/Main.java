import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("input first one: ");
        int num1 = scanner.nextInt();
        System.out.print("input second one: ");
        int num2 = scanner.nextInt();
        if(num1 > num2) {
            System.out.println(num1 + " is bigger than " + num2);
        } else if(num1 < num2) {
            System.out.println(num1 + " is smaller than " + num2);
        } else {
            System.out.println(num1 + " is same with " + num2);
        }}}