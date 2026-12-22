import java.util.Objects;
import java.util.Scanner;

public class Circular {

    static class circularQueue<T> {
        T[] circularqueue;
        int front;
        int Tail;
        int counter;
        int capacity;


        circularQueue(int capacity) {
            this.capacity = capacity;
            circularqueue = (T[]) new Object[capacity];
            front = 0;
            Tail = 0;
            counter = 0;
        }

        public boolean isEmpty() {
            return counter == 0;
        }

        public boolean full() {
            return counter == capacity;
        }

        public boolean contains(T data) {
            for (int i = 0; i < counter; i++) {
                if (Objects.equals(circularqueue[(front + i) % capacity], data)) {
                    return true;
                }
            }
            return false;
        }

        public void enqueue(T data) {
            if (full()) {
                throw new IllegalStateException("Queue-ga waa buuxsan yahay (full).");
            }
            if (contains(data)) {
                throw new IllegalArgumentException("Qiimahan " + data + " horey ayuu queue-ga ugu jiray (duplicate).");
            }
            circularqueue[Tail] = data;
            Tail = (Tail + 1) % capacity;
            counter++;
        }

        public T dequeue() {
            if (isEmpty()) {
                throw new IllegalStateException("Queue-ga waa madhan yahay (empty).");
            }
            T removed = circularqueue[front];
            circularqueue[front] = null;
            front = (front + 1) % capacity;
            counter--;
            return removed;
        }

        public void display() {
            if (isEmpty()) {
                System.out.println("queue is empty");
                return;
            }
            System.out.print("Queue  ");
            for (int i = 0; i < counter; i++) {
                System.out.print(circularqueue[(front + i) % capacity] + " ");
            }
            System.out.println();
        }

        public int search(T data) {
            for (int i = 0; i < counter; i++) {
                if (Objects.equals(circularqueue[(front + i) % capacity], data)) {
                    return i;
                }
            }
            return -1;
        }
    }

    public static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter capacity queue: ");
        int capacity = sc.nextInt();
        while (capacity <= 0) {
            System.out.print("Capacity must grater than 0 ");
            capacity = sc.nextInt();
        }

        circularQueue<Integer> q = new circularQueue<>(capacity);
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Insert element");
            System.out.println("2. Delete element");
            System.out.println("3. Display queue");
            System.out.println("4. Search element");
            System.out.println("5. Exit");
            System.out.print("choose: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter value: ");
                        int value = sc.nextInt();
                        q.enqueue(value);
                        System.out.println(value + " added the queue.");
                        break;
                    case 2:
                        int removed = q.dequeue();
                        System.out.println(removed + " was removed");
                        break;
                    case 3:
                        q.display();
                        break;
                    case 4:
                        System.out.print("enter the value searched ");
                        int key = sc.nextInt();
                        int pos = q.search(key);
                        if (pos == -1) {
                            System.out.println(key + " is not queue");
                        } else {
                            System.out.println(key + " was found ");
                        }
                        break;
                    case 5:
                        System.out.println("program stoped.");
                        break;
                    default:
                        System.out.println("invalid option.");
                }
            } catch (IllegalStateException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 5);

        sc.close();
    }
}