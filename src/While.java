import java.util.Locale;
import java.util.Scanner;

public class While {
    static void main() {
        Scanner scanner =new Scanner(System.in);
        String input ="";
        while (!input.equals("quit")){
            System.out.print("Enter the word: ");
            input = scanner.nextLine().toLowerCase(Locale.ROOT).trim();
            System.out.println(input);
        }
    }
}
