package easy.task;

import java.util.Objects;

public final class Human {
    private final String fio;
    private final String birthday;

    public Human(String fio, String birthday) {
        this.fio = fio;
        this.birthday = birthday;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Human human)) {
            return false;
        }
        return Objects.equals(fio, human.fio) && Objects.equals(birthday, human.birthday);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fio, birthday);
    }
}
