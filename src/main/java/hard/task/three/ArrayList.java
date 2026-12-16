package hard.task.three;

import java.util.Arrays;
import java.util.Objects;

public class ArrayList<E> implements SimpleList<E> {
    private Object[] data = new Object[8];
    private int size;

    @Override
    public void add(E element) {
        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
        data[size++] = element;
    }

    @Override
    public E get(int index) {
        Objects.checkIndex(index, size);
        @SuppressWarnings("unchecked")
        E element = (E) data[index];
        return element;
    }

    @Override
    public E remove(int index) {
        E element = get(index);
        System.arraycopy(data, index + 1, data, index, size - index - 1);
        data[--size] = null;
        return element;
    }

    @Override
    public int size() {
        return size;
    }
}
