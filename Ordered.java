package tri;

public class Ordered<T> implements interfacer<T> {
    private T first, second;

    public void OrderedPair(T firstItem, T secondItem) {
        first = firstItem;
        second = secondItem;
    }

    public T getFirst() { return first; }
    public T getSecond() { return second; }

    public void changeOrder() {
        T temp = first;
        first = second;
        second = temp;
    }

    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}
