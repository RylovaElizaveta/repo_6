public class Cache<T> {
    private final int maxSize;
    private final ArrayList<T> elements;

    public Cache(int n) {
        this.maxSize = n;
        this.elements = new ArrayList<>();
    }
}
