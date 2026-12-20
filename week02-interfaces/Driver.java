import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter some text: ");
        String userText = input.nextLine();

        Counter counter = new WordProcessor("The quick brown fox");

        System.out.println("Words   : " + counter.countWords(userText));
        System.out.println("Letters : " + counter.countLetters(userText));
        System.out.println("Length  : " + counter.getLength(userText));

        System.out.println("\nUsing fall-back text (null passed in):");
        System.out.println("Words   : " + counter.countWords(null));
        System.out.println("Letters : " + counter.countLetters(null));
        System.out.println("Length  : " + counter.getLength(null));

        WordProcessor wp = (WordProcessor) counter;
        wp.setText("Hello Nepal");
        System.out.println("\nAfter setText(\"Hello Nepal\"): words = " + wp.countWords(null));

        input.close();
    }
}
