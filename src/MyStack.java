public class MyStack<T> {
    private Node<T> top;
    private int size;

    public MyStack() {
        top = null;
        size = 0;
    }

    public void push(T item) {
        Node<T> n = new Node<>(item);
        n.next = top;
        top = n;
        size++;
    }

    public T pop() {
        if (isEmpty()) throw new EmptyStructureException("stack is empty");
        T item = top.data;
        top = top.next;
        size--;
        return item;
    }

    public T peek() {
        if (isEmpty()) throw new EmptyStructureException("stack is empty");
        return top.data;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // pop everything to a temp stack then push it back
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        MyStack<T> temp = new MyStack<>();
        int i = 1;
        while (!isEmpty()) {
            T item = pop();
            System.out.println(i + ") " + item);
            temp.push(item);
            i++;
        }
        while (!temp.isEmpty()) push(temp.pop());
    }
}
