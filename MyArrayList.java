public class MyArrayList<T> implements MyList<T> {

    private Object[] items;
    private int count;

    public MyArrayList() {
        items = new Object[10];
        count = 0;
    }

    // PRE: Receives an item.
    // POST: Adds the item to the list.
    public void add(T value) {

        if (count == items.length) {
            Object[] bigger = new Object[items.length * 2];

            for (int i = 0; i < count; i++) {
                bigger[i] = items[i];
            }

            items = bigger;
        }

        items[count] = value;
        count++;
    }

    // PRE: Index must be valid.
    // POST: Returns the item at the given index.
    @SuppressWarnings("unchecked")
    public T get(int index) {

        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException();
        }

        return (T) items[index];
    }

    // PRE: None.
    // POST: Returns the number of items.
    public int size() {
        return count;
    }
}