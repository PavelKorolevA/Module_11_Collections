package middle.task.four;

import java.text.Collator;
import java.util.Locale;

public record Country(String name) implements Comparable<Country> {
    public Country {
        name = name.strip();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Название страны не может быть пустым.");
        }
    }

    @Override
    public int compareTo(Country other) {
        boolean greece = name.equalsIgnoreCase("Греция");
        boolean otherGreece = other.name.equalsIgnoreCase("Греция");
        if (greece != otherGreece) {
            return greece ? -1 : 1;
        }

        Collator alphabetical = Collator.getInstance(Locale.forLanguageTag("ru"));
        int order = alphabetical.compare(name, other.name);
        return order == 0 ? name.compareTo(other.name) : order;
    }
}
