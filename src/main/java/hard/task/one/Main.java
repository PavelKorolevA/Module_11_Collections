package hard.task.one;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Введите два множества на отдельных строках.");
            if (!input.hasNextLine()) {
                return;
            }
            Set<String> left = elements(input.nextLine());
            if (!input.hasNextLine()) {
                return;
            }
            Set<String> right = elements(input.nextLine());
            System.out.println("Симметрическая разность: " + Differences.symmetricDifference(left, right));
            System.out.println("Разность первого и второго множества: " + Differences.difference(left, right));
        }
    }

    private static Set<String> elements(String line) {
        Set<String> values = new LinkedHashSet<>();
        for (String value : line.split("[\\s,{}]+")) {
            if (!value.isEmpty()) {
                values.add(value);
            }
        }
        return values;
    }
}
