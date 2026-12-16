package hard.task.three;

public interface SimpleList<E> {
    void add(E element);
    E get(int index);
    E remove(int index);
    int size();
}
