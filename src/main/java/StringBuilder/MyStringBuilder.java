package StringBuilder;

import java.util.Arrays;
import java.util.Stack;

public class MyStringBuilder {

    private char[] value;
    private int count;

    private Stack<Memento> history = new Stack<>();

    public MyStringBuilder() {
        value = new char[16];
        count = 0;
    }

    public MyStringBuilder append(String str) {
        if (str == null) {
            str = "null";
        }

        saveState();

        int len = str.length();
        ensureCapacity(count + len);

        str.getChars(0, len, value, count);
        count += len;
        return this;
    }

    public void undo() {
        if (!history.isEmpty()) {
            Memento previos = history.pop();
            this.value = previos.value;
            this.count = previos.count;
        }
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity > value.length) {
            int newCapacity = value.length * 2 + 2;
            value = Arrays.copyOf(value, newCapacity);
        }
    }

    private void saveState() {
        history.push(new Memento(
                Arrays.copyOf(value, value.length),
                count
        ));
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }

    private static class Memento {
        private final char[] value;
        private final int count;

        private Memento(char[] value, int count) {
            this.value = value;
            this.count = count;
        }
    }
}
