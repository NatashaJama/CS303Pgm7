public class MyHeap<T extends Comparable<T>> {

    private Object[] heap;
    private int size;

    public MyHeap() {
        heap = new Object[10];
        size = 0;
    }

    // PRE: Receives a value.
    // POST: Adds the value and maintains minimum heap order.
    public void add(T value) {

        if (size == heap.length) {
            Object[] bigger = new Object[heap.length * 2];

            for (int i = 0; i < size; i++) {
                bigger[i] = heap[i];
            }

            heap = bigger;
        }

        heap[size] = value;
        moveUp(size);
        size++;
    }

    // PRE: Heap cannot be empty.
    // POST: Removes and returns the smallest value.
    @SuppressWarnings("unchecked")
    public T removeMin() {

        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }

        T smallest = (T) heap[0];

        size--;

        if (size > 0) {
            heap[0] = heap[size];
            moveDown(0);
        }

        heap[size] = null;

        return smallest;
    }

    // PRE: None.
    // POST: Returns true if heap is empty.
    public boolean isEmpty() {
        return size == 0;
    }

    // PRE: Index is a valid heap position.
    // POST: Moves a value up the heap.
    @SuppressWarnings("unchecked")
    private void moveUp(int index) {

        while (index > 0) {

            int parent = (index - 1) / 2;

            T child = (T) heap[index];
            T parentValue = (T) heap[parent];

            if (child.compareTo(parentValue) >= 0) {
                break;
            }

            swap(index, parent);

            index = parent;
        }
    }

    // PRE: Index is a valid heap position.
    // POST: Moves a value down the heap.
    @SuppressWarnings("unchecked")
    private void moveDown(int index) {

        while (true) {

            int left = 2 * index + 1;
            int right = 2 * index + 2;

            int smallest = index;

            if (left < size &&
                ((T) heap[left]).compareTo((T) heap[smallest]) < 0) {
                smallest = left;
            }

            if (right < size &&
                ((T) heap[right]).compareTo((T) heap[smallest]) < 0) {
                smallest = right;
            }

            if (smallest == index) {
                break;
            }

            swap(index, smallest);

            index = smallest;
        }
    }

    // PRE: Both positions are valid.
    // POST: Swaps two heap values.
    private void swap(int first, int second) {

        Object temp = heap[first];

        heap[first] = heap[second];
        heap[second] = temp;
    }
}