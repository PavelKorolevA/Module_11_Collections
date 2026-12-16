package hard.task.three;

public class Main {
    public static void main(String[] args) {
        show("ArrayList", new ArrayList<>());
        show("LinkedList", new LinkedList<>());
    }

    private static void show(String name, SimpleList<String> list) {
        list.add("первый");
        list.add("второй");
        list.add("третий");
        System.out.printf("%s: удалили «%s», на индексе 1 осталось «%s». Размер: %d.%n",
                name, list.remove(1), list.get(1), list.size());
    }
}
