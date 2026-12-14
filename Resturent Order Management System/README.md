# Restaurant Order Management System

## 1. Overview & Purpose

The **Restaurant Order Management System** is a single-file Java application built to model how customer orders enter, wait in line, get inspected, get searched, get processed, and get cleared in a restaurant environment. Instead of using Java's built-in queue classes or a fixed-size array, the system implements a generic **`LinkedQueue<T>`** backed by a singly linked list with explicit `front` and `rear` references.

At the heart of the system is the **FIFO (First-In, First-Out)** queue discipline:
* **Arrival at the Rear:** Every new customer order is placed at the end (`rear`) of the queue so that customers are served fairly in the exact order they arrived.
* **Service at the Front:** The kitchen or cashier processes the oldest waiting order at the beginning (`front`) of the queue and removes it once processed.
* **Direct In-Code Execution:** Orders are added directly in `main` using `addOrder(...)` without requiring `Scanner` input or a graphical interface, making execution immediate, predictable, and easy to verify.

---

## 2. System Architecture & Classes

The entire program resides in **`RestaurantOrderSystem.java`** (with no package declaration) and is organized into three clearly separated components:

* **`Order` Class**
  * Stores immutable fields for each order: `id` (`int`), `name` (`String` for customer name), `food` (`String` for food item), and `price` (`double`).
  * Initializes all four attributes through a parameterized constructor and exposes clean read access via `getId()`, `getName()`, `getFood()`, and `getPrice()`.
* **`LinkedQueue<T>` Class**
  * Uses a private static generic inner class `Node<T>` containing `data` and a pointer `next` to the following node.
  * Tracks queue state using `front` (oldest element), `rear` (newest element), and `size` (total number of queued items).
  * Provides core queue operations (`enqueue`, `dequeue`, `peekFront`, `peekRear`, `isEmpty`, `size`, `clear`) plus `toList()` to iterate over elements from `front` to `rear` without mutating the queue.
* **`RestaurantOrderSystem` Class**
  * Holds a static `LinkedQueue<Order>` instance and provides formatting (`formatPrice`) as well as business-level operations (`addOrder`, `displayAll`, `displayFirst`, `displayLast`, `processFirst`, `searchOrder`, `totalValue`, `remainingOrdersSummary`, and `clearAll`).
  * Runs a complete end-to-end demonstration inside `main` covering order creation, inspection, counting, searching, processing, remaining summary, and clearing.

---

## 3. FIFO Linked-List Mechanics

Understanding how `front`, `rear`, and `size` change during operations is essential to verifying why the queue behaves properly in edge cases:

### Enqueue (`enqueue(T item)`)
1. Allocates a new `Node<T>` holding `item` with `next = null`.
2. If `rear == null` (the queue is currently empty), sets both `front` and `rear` to `newNode`.
3. Otherwise, links the current `rear.next = newNode` and updates `rear = newNode`.
4. Increments `size` by `1`.

### Dequeue (`dequeue()`)
1. Checks `isEmpty()`; if empty, throws an `IllegalStateException("Queue is empty")`.
2. Saves `front.data` in `data` and advances `front = front.next`.
3. If `front` becomes `null` (meaning the last remaining item was removed), sets `rear = null` so no stale tail reference remains.
4. Decrements `size` by `1` and returns `data`.

### Peeking, Counting, and Clearing
* `peekFront()` and `peekRear()` safely return `null` when empty, or the element at `front` / `rear` when non-empty, without removing any node.
* `isEmpty()` returns `size == 0`, and `size()` returns the current element count in constant time.
* `clear()` detaches all nodes by setting `front = null`, `rear = null`, and `size = 0`.

---

## 4. Supported Operations & Workflow

| Operation | Method(s) Used | Behavior & Effect on Queue |
| :--- | :--- | :--- |
| **Add Order** | `addOrder(...)` -> `queue.enqueue(...)` | Creates an `Order`, appends it at `rear`, increments `size`, and prints confirmation. |
| **Display All Orders** | `displayAll()` -> `queue.toList()` | Lists every order from `front` to `rear` with formatted price (`$0.00`), or reports none if empty. |
| **Display First Order** | `displayFirst()` -> `queue.peekFront()` | Shows the order currently at the `front` without removing it. |
| **Display Last Order** | `displayLast()` -> `queue.peekRear()` | Shows the order currently at the `rear` without removing it. |
| **Count Orders** | `queue.size()` | Prints the total number of orders currently waiting in the queue. |
| **Search Order (ID)** | `searchOrder(int id)` -> `queue.toList()` | Scans queued orders for a matching `id` and displays it or reports that it was not found. |
| **Process First Order** | `processFirst()` -> `queue.dequeue()` | Removes and returns the `front` order (`FIFO`) and prints what was processed and removed. |
| **Remaining Orders** | `remainingOrdersSummary()` | Prints remaining `Count`, `Total value` (`totalValue()`), and the remaining order list. |
| **Clear All Orders** | `clearAll()` -> `queue.clear()` | Removes all orders from the queue and resets `size` to `0`. |

---

## 5. Time & Space Complexity

Let $n$ be the number of orders currently stored in `LinkedQueue<T>`:

* **`enqueue` / `addOrder`**: **O(1)** time because insertion happens directly at `rear`; **O(1)** extra space per node.
* **`dequeue` / `processFirst`**: **O(1)** time because removal happens directly at `front`; **O(1)** extra space.
* **`peekFront` / `peekRear` / `isEmpty` / `size`**: **O(1)** time and **O(1)** space.
* **`displayAll` / `searchOrder` / `totalValue` / `toList`**: **O(n)** time because each node from `front` to `rear` is visited once; `toList()` uses **O(n)** temporary list space.
* **`clear` / `clearAll`**: **O(1)** time to reset `front`, `rear`, and `size` (eligible nodes are reclaimed by Java's garbage collector).
* **Overall Queue Storage**: **O(n)** space proportional to the number of active orders.

---

