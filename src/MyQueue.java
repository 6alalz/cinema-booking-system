public class MyQueue<T> {
    private Node<T> front, rear;
    private int size;

    public MyQueue() {
        front = rear = null;
        size = 0;
    }

    public void enqueue(T item) {
        Node<T> n = new Node<>(item);
        if (isEmpty()) front = n;
        else rear.next = n;
        rear = n;
        size++;
    }

    public T dequeue() {
        if (isEmpty()) throw new EmptyStructureException("queue is empty");
        T item = front.data;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return item;
    }

    public T peek() {
        if (isEmpty()) throw new EmptyStructureException("queue is empty");
        return front.data;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // dequeue and enqueue each item once so the queue stays the same
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        int count = size;
        for (int i = 1; i <= count; i++) {
            T item = dequeue();
            System.out.println(i + ") " + item);
            enqueue(item);
        }
    }
}
