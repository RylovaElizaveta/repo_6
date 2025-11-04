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
}
