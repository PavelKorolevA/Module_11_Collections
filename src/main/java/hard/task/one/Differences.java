package hard.task.one;

import java.util.LinkedHashSet;
import java.util.Set;

public final class Differences {
    private Differences() {
    }

    public static <E> Set<E> difference(Set<E> left, Set<E> right) {
        Set<E> result = new LinkedHashSet<>(left);
        result.removeAll(right);
        return result;
    }

    public static <E> Set<E> symmetricDifference(Set<E> left, Set<E> right) {
        Set<E> result = difference(left, right);
        result.addAll(difference(right, left));
        return result;
    }
}
