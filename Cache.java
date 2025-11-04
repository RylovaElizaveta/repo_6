public class Cache<T> {
    private final int maxSize;
    private final ArrayList<T> elements;

    public Cache(int n) {
        this.maxSize = n;
        this.elements = new ArrayList<>();
    }

    public void add(T item) {
        if (elements.size() >= maxSize) {
            elements.remove(0);
        }
        elements.add(item);
    }

    public boolean remove(T item) {
        return elements.remove(item);
    }

    public boolean exists(T item) {
        return elements.contains(item);
    }

    public T getFirst() {
        if (elements.isEmpty()) {
            return null;
        } else {
            return elements.get(0);
        }
    }
    public T getLast() {
        if (elements.isEmpty()) {
            return null;
        } else {
            return elements.get(elements.size() - 1);
        }
    }

    public T getItemByIndex(int i) {
        if (i >= 0 && i < elements.size()) {
            return elements.get(i);
        } else {
            return null;
        }
    }
}
