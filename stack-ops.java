import java.util.*;

class Stack {
    private int arr[];
    private int top;

    Stack(int capacity) {
        this.arr = new int[capacity];
        this.top = -1;
    }

    public boolean isFull() {
        return top == arr.length - 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void push(int ele) {
        if (isFull()) {
            System.out.println("Stack Overflow");
            return;
        }
        arr[++top] = ele;
    }

    public void pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return;
        }
        System.out.println("Popped element is: " + arr[top--]);
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Stack elements (top to bottom):");
        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }
}

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter limit of stack: ");
        int capacity = sc.nextInt();
        Stack stack = new Stack(capacity);

        while (true) {
            System.out.println("\nEnter your choice:");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Stack is full?");
            System.out.println("4. Stack is empty?");
            System.out.println("5. Display stack elements");
            System.out.println("6. Exit");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter element to add: ");
                    stack.push(sc.nextInt());
                    break;
                case 2:
                    stack.pop();
                    break;
                case 3:
                    System.out.println("Is full: " + stack.isFull());
                    break;
                case 4:
                    System.out.println("Is empty: " + stack.isEmpty());
                    break;
                case 5:
                    stack.display();
                    break;
                case 6:
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
