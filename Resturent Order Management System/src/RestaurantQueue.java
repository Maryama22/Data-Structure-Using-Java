import java.util.List;
import java.util.Scanner;

class Order {
    private  int id;
    private  String name;
    private  String food;
    private  double price;

    public Order(int id, String name, String food, double price) {
        this.id = id;
        this.name = name;
        this.food = food;
        this.price = price;
    }

    public int getId() {
        return id;
    }
    public String getName()   {
        return name;
    }
    public String getFood()   {
        return food;
    }
    public double getPrice()  {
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

    private Node<T> front = null;   // first order
    private Node<T> rear = null;    // last order
    private int size = 0;

    // add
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

    // remove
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

        return isEmpty() ? null : front.data;
    }

    public T peekRear() {
        return isEmpty() ? null : rear.data;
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
        List<T> list = new java.util.ArrayList<>();
        for (Node<T> cur = front; cur != null; cur = cur.next) {
            list.add(cur.data);
        }
        return list;
    }
}

public class RestaurantQueue {

    private static final LinkedQueue<Order> queue = new LinkedQueue<>();

    static String formatPrice(double price) {
        return String.format("$%.2f", price);
    }

    // check the id
    static boolean idExists(int id) {
        for (Order o : queue.toList()) {
            if (o.getId() == id) {
                return true;
            }
        }
        return false;
    }

    // read a valid id entered user
    static int readId(Scanner sc) {
        while (true) {
            System.out.print("order id: ");
            try {
                int id = Integer.parseInt(sc.nextLine().trim());
                if (id <= 0) {
                    System.out.println("ID must be greater than 0");
                } else if (idExists(id)) {
                    System.out.println("this id already exist, enter anather one");
                } else {
                    return id;
                }
            } catch (NumberFormatException e) {
                System.out.println("please enter a valid number");
            }
        }
    }

    // read valid prize
    static double readPrice(Scanner sc) {
        while (true) {
            System.out.print("prize: ");
            try {
                double p = Double.parseDouble(sc.nextLine().trim());
                if (p >= 0) {
                    return p;
                }
                System.out.println("prize must be greater 0.");
            } catch (NumberFormatException e) {
                System.out.println("please enter valid number.");
            }
        }
    }

    static void addOrder(int id, String name, String food, double price) {
        queue.enqueue(new Order(id, name, food, price));
        System.out.println("order " + id + " has been aded.");
    }

    static void displayAll() {
        if (queue.isEmpty()) {
            System.out.println("no orders.");
            return;
        }
        for (Order o : queue.toList()) {
            System.out.println(o.getId() + " | " + o.getName() + " | " + o.getFood() + " | " + formatPrice(o.getPrice()));
        }
    }

    static void displayFirst() {
        Order o = queue.peekFront();
        if (o == null) {
            System.out.println("no order.");
            return;
        }
        System.out.println("first order: " + o.getId() + " | " + o.getName() + " | " + o.getFood() + " | " + formatPrice(o.getPrice()));
    }

    static void displayLast() {
        Order o = queue.peekRear();
        if (o == null) {
            System.out.println("no order.");
            return;
        }
        System.out.println("last order: " + o.getId() + " | " + o.getName() + " | " + o.getFood() + " | " + formatPrice(o.getPrice()));
    }

    static void processFirst() {
        if (queue.isEmpty()) {
            System.out.println("no order.");
            return;
        }
        Order o = queue.dequeue();
        System.out.println(" processing : " + o.getId() + " - " + o.getFood());
    }

    static void searchOrder(int id) {
        for (Order o : queue.toList()) {
            if (o.getId() == id) {
                System.out.println("found: " + o.getId() + " | " + o.getName() + " | " + o.getFood() + " | " + formatPrice(o.getPrice()));
                return;
            }
        }
        System.out.println("order" + id + " was not found.");
    }

    static double totalValue() {
        double total = 0;
        for (Order o : queue.toList()) {
            total += o.getPrice();
        }
        return total;
    }

    static void clearAll() {
        queue.clear();
        System.out.println("all order have been cleared");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. add order");
            System.out.println("2. dispaly all orders");
            System.out.println("3. display first order");
            System.out.println("4. display last order");
            System.out.println("5. Process first order");
            System.out.println("6. count orders");
            System.out.println("7. search order (ID)");
            System.out.println("8. remaining orders(count and total value)");
            System.out.println("9. clear all orders");
            System.out.println("0. exit");
            System.out.print("choose: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                choice = -1;
            }

            if (choice == 1) {
                int id = readId(sc);
                System.out.print("customer name: ");
                String name = sc.nextLine();
                System.out.print("food: ");
                String food = sc.nextLine();
                double price = readPrice(sc);
                addOrder(id, name, food, price);

            } else if (choice == 2) {
                displayAll();

            } else if (choice == 3) {
                displayFirst();

            } else if (choice == 4) {
                displayLast();

            } else if (choice == 5) {
                processFirst();

            } else if (choice == 6) {
                System.out.println("number order: " + queue.size());

            } else if (choice == 7) {
                System.out.print("enter order id: ");
                try {
                    int searchId = Integer.parseInt(sc.nextLine().trim());
                    searchOrder(searchId);
                } catch (NumberFormatException e) {
                    System.out.println("order id must be number");
                }

            } else if (choice == 8) {
                System.out.println("reaminnig order: " + queue.size());
                System.out.println("total value: " + formatPrice(totalValue()));

            } else if (choice == 9) {
                clearAll();

            } else if (choice == 0) {
                System.out.println("close.");

            } else {
                System.out.println("invalid choice select number 0 to 9");
            }

        } while (choice != 0);

        sc.close();
    }
}