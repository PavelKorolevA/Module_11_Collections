package hard.task.two;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Введите скобочную последовательность: ");
            if (input.hasNextLine()) {
                System.out.println(BracketSequence.isValid(input.nextLine())
                        ? "Правильная последовательность." : "Неправильная последовательность.");
            }
        }
    }
}
