package middle.task.four;

import java.util.Scanner;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Введите названия стран через запятую: ");
            if (!input.hasNextLine()) {
                return;
            }
            var countries = new TreeSet<Country>();
            countries.add(new Country("Греция"));
            for (String name : input.nextLine().split(",")) {
                if (!name.isBlank() && !name.strip().equalsIgnoreCase("Греция")) {
                    countries.add(new Country(name));
                }
            }
            System.out.println(countries.stream().map(Country::name).collect(Collectors.joining(", ")));
        }
    }
}
