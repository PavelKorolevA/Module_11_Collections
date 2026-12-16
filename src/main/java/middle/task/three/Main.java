package middle.task.three;

import java.util.Scanner;
import middle.task.one.WordCounter;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Введите текст: ");
            if (!input.hasNextLine()) {
                return;
            }
            var words = WordCounter.rankedWords(input.nextLine());
            if (words.isEmpty()) {
                System.out.println("В тексте нет слов.");
                return;
            }
            var first = words.getFirst();
            System.out.printf("%s [%d]%n", first.getKey(), first.getValue());
        }
    }
}
