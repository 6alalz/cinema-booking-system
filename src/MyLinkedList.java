public class MyLinkedList<T extends HasId> {
    private Node<T> head;
    private Node<T> tail;
    private int size;

    public MyLinkedList() {
        head = tail = null;
        size = 0;
    }

    // add at the end
    public void add(T item) {
        Node<T> n = new Node<>(item);
        if (head == null) {
            head = tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }

    // keeps the list sorted by id
    public void insertSorted(T item) {
        Node<T> n = new Node<>(item);
        if (head == null || item.getId() < head.data.getId()) {
            n.next = head;
            head = n;
            if (tail == null) tail = n;
            size++;
            return;
        }
        Node<T> cur = head;
        while (cur.next != null && cur.next.data.getId() < item.getId()) {
            cur = cur.next;
        }
        n.next = cur.next;
        cur.next = n;
        if (n.next == null) tail = n;
        size++;
    }

    // returns null if not found
    public T remove(int id) {
        if (isEmpty()) throw new EmptyStructureException("list is empty");

        if (head.data.getId() == id) {
            T temp = head.data;
            head = head.next;
            if (head == null) tail = null;
            size--;
            return temp;
        }
        Node<T> cur = head;
        while (cur.next != null && cur.next.data.getId() != id) {
            cur = cur.next;
        }
        if (cur.next == null) return null;

        T temp = cur.next.data;
        if (cur.next == tail) tail = cur;
        cur.next = cur.next.next;
        size--;
        return temp;
    }

    public T search(int id) {
        Node<T> cur = head;
        while (cur != null) {
            if (cur.data.getId() == id) return cur.data;
            cur = cur.next;
        }
        return null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public Node<T> getHead() {
        return head;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Nothing to show");
            return;
        }
        Node<T> cur = head;
        while (cur != null) {
            System.out.println(cur.data);
            cur = cur.next;
        }
    }
}
