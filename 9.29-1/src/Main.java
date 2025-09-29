import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("input a sentence: ");
        String input = scanner.nextLine();
        int letters = 0, spaces = 0, numbers = 0, others = 0;
        for(char c : input.toCharArray()) {
            if(Character.isLetter(c)) {
                letters++;
            } else if(Character.isDigit(c)) {
                numbers++;
            } else if(Character.isWhitespace(c)) {
                spaces++;
            } else {
                others++;
            }}
        System.out.println("letters: " + letters);
        System.out.println("spaces: " + spaces);
        System.out.println("numbers: " + numbers);
        System.out.println("others: " + others);
    }}
