import java.util.NoSuchElementException;
import java.util.Arrays; 

public class BookstoreOrderSystem {

    static class Book implements Comparable<Book> {
        String title;
        String author;

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        @Override
        public String toString() {
            return "Book(title='" + title + "')";
        }


        @Override
        public int compareTo(Book other) {
            return this.title.compareTo(other.title);
        }
    }

    static class Order {
        int orderId;
        String customerName;
        Book[] books;

        public Order(int orderId, String customerName, Book[] books) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.books = books;
        }

        @Override
        public String toString() {
            return "Order(ID=" + orderId + ", Customer='" + customerName + "')";
        }
    }

    // ==========================================================
    // --- TASK 2: IMPLEMENTATION OF DATA STRUCTURES ---
    // ==========================================================


    static class OrderQueue<E> {

        private static class Node<E> {
            private E element;
            private Node<E> next;

            public Node(E element) {
                this.element = element;
                this.next = null;
            }
        }

        private Node<E> head;
        private Node<E> tail;
        private int size;

        public OrderQueue() {
            this.head = null;
            this.tail = null;
            this.size = 0;
        }


        public void offer(E element) {
            Node<E> newNode = new Node<>(element);
            if (isEmpty()) {
                this.head = newNode;
                this.tail = newNode;
            } else {
                this.tail.next = newNode;
                this.tail = newNode;
            }
            this.size++;
        }


        public E poll() {
            if (isEmpty()) {
                throw new NoSuchElementException("Queue is empty.");
            }
            E elementToReturn = this.head.element;
            this.head = this.head.next;
            if (this.head == null) {
                this.tail = null;
            }
            this.size--;
            return elementToReturn;
        }

        public E peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Queue is empty.");
            }
            return this.head.element;
        }

        public int size() {
            return this.size;
        }

        public boolean isEmpty() {
            return this.size == 0;
        }
    }

    // --- 2. LIFO Stack Implementation (from Lecture 02) ---

    static class OrderStack<E> {
        private static class Node<E> {
            private E element;
            private Node<E> previous;

            public Node(E element, Node<E> previous) {
                this.element = element;
                this.previous = previous;
            }
        }

        private Node<E> top;
        private int size;

        public OrderStack() {
            this.top = null;
            this.size = 0;
        }


        public void push(E element) {
            Node<E> newNode = new Node<>(element, this.top);
            this.top = newNode;
            this.size++;
        }


        public E pop() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack is empty.");
            }
            E elementToReturn = this.top.element;
            // The new top is the previous node
            this.top = this.top.previous;
            this.size--;
            return elementToReturn;
        }

        public E peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack is empty.");
            }
            return this.top.element;
        }

        public int size() {
            return this.size;
        }

        public boolean isEmpty() {
            return this.size == 0;
        }
    }

    // --- 3. Sorting Algorithm Implementation ---

    public static void insertionSort(Comparable[] array) {
        for (int i = 1; i < array.length; i++) {
            Comparable temp = array[i];
            
            int j = i - 1;


            while (j >= 0 && array[j].compareTo(temp) > 0) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = temp;
        }
    }
    
    // --- 4. Searching Algorithm Implementations (from Lecture 06) ---


    public static Order linearSearch(Order[] orders, int orderId) {
        for (int i = 0; i < orders.length; i++) {
            if (orders[i].orderId == orderId) {
                return orders[i];
            }
        }
        return null;
    }


    public static Order binarySearch(Order[] sortedOrders, int orderId) {
        int start = 0;
        int end = sortedOrders.length - 1;

        while (end >= start) {
            int mid = (start + end) / 2;
            if (sortedOrders[mid].orderId < orderId) {
                start = mid + 1;
            } else if (sortedOrders[mid].orderId > orderId) {
                end = mid - 1;
            } else {
                return sortedOrders[mid];
            }
        }
        return null;
    }


    // ==========================================================
    // --- TASK 3: DEMONSTRATION OF IMPLEMENTATIONS ---
    // ==========================================================

    public static void main(String[] args) {
        System.out.println("--- Starting Online Bookstore Order System ---");

        // 1. Create the Queue
        OrderQueue<Order> orderProcessingQueue = new OrderQueue<>();

        // 2. Create sample books and orders
        Book book1 = new Book("Data Structures 101", "A. Coder");
        Book book2 = new Book("Algorithms Explained", "T. Hacker");
        Book book3 = new Book("Java for Beginners", "I. Programmer");

        Order order101 = new Order(101, "Alice", new Book[]{book1, book2});
        Order order102 = new Order(102, "Bob", new Book[]{book3});
        Order order103 = new Order(103, "Charlie", new Book[]{book3, book1, book2});

        // 3. Demonstrate Queue (FIFO)
        System.out.println("\n[Demonstrating Queue (FIFO)]");
        orderProcessingQueue.offer(order101);
        orderProcessingQueue.offer(order102);
        orderProcessingQueue.offer(order103);
        System.out.println("Orders 101, 102, 103 added to queue. Queue size: " + orderProcessingQueue.size());

        Order currentOrder = orderProcessingQueue.poll();
        System.out.println("Processing first order: " + currentOrder + "");
        
        // This array will hold processed orders for searching
        Order[] processedOrders = new Order[3];
        processedOrders[0] = currentOrder;

        // 4. Demonstrate Sorting Algorithm
        System.out.println("\n[Demonstrating Insertion Sort (on Order 103)]");
        currentOrder = orderProcessingQueue.poll(); // This is order 102
        processedOrders[1] = currentOrder;

        currentOrder = orderProcessingQueue.poll(); // This is order 103
        processedOrders[2] = currentOrder;
        
        System.out.println("Books in " + currentOrder + " BEFORE sorting:");
        System.out.println(Arrays.toString(currentOrder.books));

        // Call the Insertion Sort algorithm
        insertionSort(currentOrder.books);

        
        System.out.println("Books in " + currentOrder + " AFTER sorting (by title):");
        System.out.println(Arrays.toString(currentOrder.books));
        
        System.out.println("Queue is now empty: " + orderProcessingQueue.isEmpty());

        // 5. Demonstrate Searching Algorithms
        // Note: The 'processedOrders' array is [101, 102, 103], which is already sorted by ID.
        // This allows Binary Search to work.
        System.out.println("\n[Demonstrating Searching Algorithms]");
        int idToFind = 102;
        
        // Linear Search
        Order foundOrderLinear = linearSearch(processedOrders, idToFind);
        if (foundOrderLinear != null) {
            System.out.println("Linear Search: Found order " + idToFind + " for customer " + foundOrderLinear.customerName);
        } else {
            System.out.println("Linear Search: Order " + idToFind + " not found.");
        }
        
        // Binary Search
        Order foundOrderBinary = binarySearch(processedOrders, idToFind);
        if (foundOrderBinary != null) {
            System.out.println("Binary Search: Found order " + idToFind + " for customer " + foundOrderBinary.customerName);
        } else {
            System.out.println("Binary Search: Order " + idToFind + " not found.");
        }

        // 6. Demonstrate Stack (LIFO)
        System.out.println("\n[Demonstrating Stack (LIFO) for 'Undo' action]");
        OrderStack<String> actionStack = new OrderStack<>();
        actionStack.push("Action: Add book 1");
        actionStack.push("Action: Add book 2");
        actionStack.push("Action: Remove book 1");
        System.out.println("Stack size: " + actionStack.size());
        
        String lastAction = actionStack.pop();
        System.out.println("Popped (Undo): " + lastAction);
        System.out.println("Next action on stack: " + actionStack.peek());
        System.out.println("Stack size after pop: " + actionStack.size());
    }
}