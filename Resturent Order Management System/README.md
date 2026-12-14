Restaurant Order Management System

A console-based Java application that manages restaurant orders using a FIFO queue built from a linked list. Orders are added at the rear and processed from the front, in the order they arrived.

Features

• Add a new order with a unique Order ID, customer name, food, and price
• Display all pending orders
• Display the first order (front of the queue)
• Display the last order (rear of the queue)
• Process the first order (remove it from the queue)
• Count the number of orders
• Search for an order by ID
• Show the remaining orders with their total value
• Clear all orders
• Input validation for IDs and prices

Project Structure

The project uses a single file:

RestaurantQueue.java

The file contains three classes:

Class	Description
Order	Stores the details of one order: ID, customer name, food, and price
LinkedQueue<T>	A generic FIFO queue implemented with linked nodes
RestaurantQueue	The main class with the console menu and the program logic

Note: The public class RestaurantQueue must be saved in a file named RestaurantQueue.java. Java requires this exact match.

Requirements

• Java 8 or newer
• A terminal, or an IDE such as IntelliJ IDEA, Eclipse, or VS Code

How to Run

Using the terminal:

javac RestaurantQueue.java
java RestaurantQueue

Using an IDE: Open RestaurantQueue.java and click Run.

Menu

1. Add order
2. Display all orders
3. Display first order
4. Display last order
5. Process first order
6. Count orders
7. Search order (ID)
8. Remaining orders (count and total value)
9. Clear all orders
0. Exit

Example Usage

Choose: 1
Order ID: 100
Customer name: maryan
Food: pizza
Price: 10
Order 100 has been added.

Choose: 1
Order ID: 102
Customer name: asiya
Food: burger
Price: 8
Order 102 has been added.

Choose: 5
Processing: 100 - pizza

Choose: 3
First order: 100 | maryan | pizza | $10.00

How It Works

Queue (FIFO)

LinkedQueue keeps two references:

• front points to the first order, which is the next one to be processed.
• rear points to the last order, where new orders are added.
Operation	What happens	Method
Add an order	A new node is linked after rear	enqueue()
Process an order	The node at front is removed	dequeue()
View the first or last order	Reads front or rear without removing anything	peekFront(), peekRear()
List all orders	Copies the nodes into an ArrayList for display or search	toList()

Order IDs

Each order needs a unique positive integer ID. The user enters it when adding an order, and the program rejects IDs that are zero, negative, or already in the queue.

Input Validation

• readId() accepts only positive integers that are not already in use.
• readPrice() accepts only numbers that are zero or greater.
• Invalid menu choices show an error message and return to the menu.

Limitations

• Orders are stored in memory only, so they are lost when the program closes.
• Processed orders are removed and cannot be recovered.

Possible Improvements

• Save orders to a file or database.
• Add a graphical user interface (Swing or JavaFX).
• Show the list of processed orders.

Author

Maryan Abdi Hussein
