public class MyBox<T extends Comparable<T>> implements Comparable<MyBox<T>> {

    private T item;

    public void add(T item) {
        this.item = item;
    }

    public T get() {
        return item;
    }

    public boolean isEmpty() {
        return item == null;
    }

    @Override
    public int compareTo(MyBox<T> otherBox) {
        return this.item.compareTo(otherBox.get());
    }

    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.println(element);
        }
    }

    public static <T extends Comparable<T>> T findMax(MyBox<T> box1, MyBox<T> box2) {
        return box1.get().compareTo(box2.get()) > 0 ? box1.get() : box2.get();
    }
}