public class Main {
    public static void main(String[] args) {
        Cache<String> cache = new Cache<>(4);

        cache.add("Q");
        cache.add("W");
        cache.add("E");
        cache.add("R");
        cache.add("T");

        System.out.println("Exists Q: " + cache.exists("Q"));
        System.out.println("Exists W: " + cache.exists("W"));
        System.out.println("Exists E: " + cache.exists("E"));
        System.out.println("Exists R: " + cache.exists("R"));
        System.out.println("Exists T: " + cache.exists("T"));

        System.out.println("Remove T: " + cache.remove("T"));

        System.out.println("First element: " + cache.getFirst());
        System.out.println("Last element: " + cache.getLast());
        System.out.println("Index 2: " + cache.getItemByIndex(2));
    }
}
