package hard.task.two;

import java.util.ArrayDeque;
import java.util.Deque;

public final class BracketSequence {
    private BracketSequence() {
    }

    public static boolean isValid(String sequence) {
        Deque<Character> expectedClosings = new ArrayDeque<>();
        for (char symbol : sequence.toCharArray()) {
            switch (symbol) {
                case '(' -> expectedClosings.push(')');
                case '[' -> expectedClosings.push(']');
                case '{' -> expectedClosings.push('}');
                case ')', ']', '}' -> {
                    if (expectedClosings.isEmpty() || expectedClosings.pop() != symbol) {
                        return false;
                    }
                }
                default -> {
                    if (!Character.isWhitespace(symbol)) {
                        return false;
                    }
                }
            }
        }
        return expectedClosings.isEmpty();
    }
}
