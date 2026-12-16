package easy.task;

import java.util.HashSet;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Human first = new Human("Василий Пупкин", "01.01.1990");
        Human second = new Human("Василий Пупкин", "01.01.1990");
        System.out.println("Равны: " + first.equals(second));
        System.out.println("Различных людей: " + new HashSet<>(List.of(first, second)).size());
    }
}
