package middle.task.two;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Введите целые числа через пробел: ");
            if (!input.hasNextLine()) {
                return;
            }
            String line = input.nextLine().strip();
            Set<Integer> numbers = new HashSet<>();
            if (!line.isEmpty()) {
                try {
                    for (String token : line.split("\\s+")) {
                        numbers.add(Integer.parseInt(token));
                    }
                } catch (NumberFormatException exception) {
                    System.out.println("Допустимы только целые числа типа int.");
                    return;
                }
            }
            System.out.println("Различных чисел: " + numbers.size());
        }
    }
}
