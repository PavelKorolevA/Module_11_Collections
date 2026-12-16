package middle.task.one;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Введите текст: ");
            if (!input.hasNextLine()) {
                return;
            }
            WordCounter.rankedWords(input.nextLine()).forEach(
                    entry -> System.out.printf("%s [%d]%n", entry.getKey(), entry.getValue()));
        }
    }
}
