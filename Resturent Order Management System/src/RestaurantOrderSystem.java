import java.util.ArrayList;
import java.util.List;

class Order {
    private int id;
    private  String name;
    private String food;
    private  double price;

    public Order(int id, String name, String food, double price) {
        this.id = id;
        this.name = name;
        this.food = food;
        this.price = price;
    }

    public int getId()       {
        return id;
    }
    public String getName()  {
        return name;
    }
    public String getFood()  {
        return food;
    }
    public double getPrice() {
        return price;
    }
}

class LinkedQueue<T> {
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> front = null;
    private Node<T> rear = null;
    private int size = 0;

    public void enqueue(T item) {
        Node<T> newNode = new Node<>(item);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        T data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }

    public T peekFront() {
        return isEmpty() ?  null :
        front.data;

    }

    public T peekRear() {
        return isEmpty() ? null :
                rear.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }

    public List<T> toList() {
        List<T> list = new ArrayList<>();
        for (Node<T> cur = front; cur != null; cur = cur.next) {
            list.add(cur.data);
        }
        return list;
    }
}

public class RestaurantOrderSystem {

    private static final LinkedQueue<Order> queue = new LinkedQueue<>();

    static String formatPrice(double price) {
        return String.format("$%.2f", price);
    }

    static void addOrder(int id, String name, String food, double price) {
        queue.enqueue(new Order(id, name, food, price));
        System.out.println("order " + id + " has been added.");
    }

    static void displayAll() {
        System.out.println("\n--- Display All Orders ---");
        if (queue.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }
        for (Order o : queue.toList()) {
            System.out.println(o.getId() + " | " + o.getName() + " | " + o.getFood() + " | " + formatPrice(o.getPrice()));
        }
    }

    static void displayFirst() {
        System.out.println("\n--- First Order ---");
        Order o = queue.peekFront();
        if (o == null) {
            System.out.println("No orders available.");
            return;
        }
        System.out.println("first order: " + o.getId() + " | " + o.getName() + " | " + o.getFood() + " | " + formatPrice(o.getPrice()));
    }

    static void displayLast() {
        System.out.println("\n--- Last Order ---");
        Order o = queue.peekRear();
        if (o == null) {
            System.out.println("No orders available.");
            return;
        }
        System.out.println("last order: " + o.getId() + " | " + o.getName() + " | " + o.getFood() + " | " + formatPrice(o.getPrice()));
    }

    static void processFirst() {
        System.out.println("\n--- Process First Order ---");
        if (queue.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }
        Order o = queue.dequeue();
        System.out.println("Processed and removed from queue: " + o.getId() + " | " + o.getName() + " | " + o.getFood() + " | " + formatPrice(o.getPrice()));
    }

    static void searchOrder(int id) {
        System.out.println("\n--- Search Order (ID: " + id + ") ---");
        for (Order o : queue.toList()) {
            if (o.getId() == id) {
                System.out.println("Found: " + o.getId() + " | " + o.getName() + " | " + o.getFood() + " | " + formatPrice(o.getPrice()));
                return;
            }
        }
        System.out.println("Order " + id + " not found.");
    }

    static double totalValue() {
        double total = 0;
        for (Order o : queue.toList()) {
            total += o.getPrice();
        }
        return total;
    }

    static void remainingOrdersSummary() {
        System.out.println("\n--- Remaining Orders ---");
        System.out.println("Count: " + queue.size());
        System.out.println("Total value: " + formatPrice(totalValue()));
        if (!queue.isEmpty()) {
            System.out.println("Remaining list:");
            for (Order o : queue.toList()) {
                System.out.println("  " + o.getId() + " | " + o.getName() + " | " + o.getFood() + " | " + formatPrice(o.getPrice()));
            }
        }
    }

    static void clearAll() {
        System.out.println("\n--- Clear All Orders ---");
        queue.clear();
        System.out.println("all orders have been cleared.");
    }

    public static void main(String[] args) {
        addOrder(100, "maryan", "pizza", 10.00);
        addOrder(101, "asia", "burger", 8.00);
        addOrder(102, "omar", "pasta", 6.50);
        addOrder(103, "hodan", "rice", 5.00);

        displayAll();
        displayFirst();
        displayLast();

        System.out.println("\n--- Count Orders ---");
        System.out.println("Total orders: " + queue.size());

        searchOrder(102);


        processFirst();
        remainingOrdersSummary();

        clearAll();
    }
}