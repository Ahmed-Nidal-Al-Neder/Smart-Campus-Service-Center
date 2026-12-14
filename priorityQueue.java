package smartcampusservicecenter;

public class priorityQueue<T> {
    private class Node<T> {
        T data;
        int priority;
        Node<T> next;

        public Node(T data, int priority) {
            this.data = data;
            this.priority = priority;
            this.next = null;
        }
    }

    private Node<T> head;
    private int size;

    public priorityQueue() {
        this.head = null;
        this.size = 0;
    }

    public void add(T item, int priority) {
        Node <T> newNode = new Node(item, priority);
        if (head == null || priority < head.priority) {
            newNode.next = head;
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null && current.next.priority <= priority) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public T poll() {
        if (isEmpty()) {
            System.out.println("Priority Queue is empty");
            return null;
        }
        T data =  head.data;
        head = head.next;
        size--;
        return data;
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Priority Queue is empty");
            return null;
        }
        return head.data;
    }

    public int getSize() {
        return size;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Priority Queue is empty");
            return;
        }
        Node current = head;
        int index = 1;
        while (current != null) {
            System.out.println(index + ". " + current.data);
            current = current.next;
            index++;
        }
    }
}