public class MyPriorityQueue<T extends Comparable<T>> {

    private MyHeap<T> heap;

    public MyPriorityQueue() {
        heap = new MyHeap<T>();
    }

    // PRE: Receives a value.
    // POST: Adds the value to the priority queue.
    public void enqueue(T value) {
        heap.add(value);
    }

    // PRE: Queue cannot be empty.
    // POST: Removes and returns the smallest value.
    public T dequeue() {
        return heap.removeMin();
    }

    // PRE: None.
    // POST: Returns true if queue is empty.
    public boolean isEmpty() {
        return heap.isEmpty();
    }
}