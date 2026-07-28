class CircularLinkedList
{
    private static class Node
    {
        int val;
        Node next;
        
        Node(int val)
        {
            this.val = val;
        }
    }
    
    Node head = null;
    Node tail = null;
    int size = 0;
    
    public CircularLinkedList()
    {
    }
    
    private Node getNodeAtIndex(int index)
    {
        if (index < 0 || index >= size)
        {
            return null;
        }

        Node temp = head;
        for (int i = 0; i < index; i++)
        {
            temp = temp.next;
        }
        return temp;
    }
    
    public void addAtHead(int val)
    {
        Node newNode = new Node(val);
        
        if (size == 0)
        {
            head = newNode;
            newNode.next = head;
            tail = head;
        }
        else
        {
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }
        size++;
    }
    
    public void deleteAtIndex(int index)
    {
        if (index < 0 || index >= size)
        {
            return;
        }
        if (size == 1)
        {
            head = null;
            tail = null;
        }
        else if (index == 0)
        {
            head = head.next;
            tail.next = head;
        }
        else if (index == size - 1)
        {
            Node prev = getNodeAtIndex(index - 1);
            prev.next = head;
            tail = prev;
        }
        else
        {
            Node prev = getNodeAtIndex(index - 1);
            prev.next = prev.next.next;
        }
        size--;
    }
    
    public void display()
    {
        if (size == 0)
        {
            System.out.println("List is empty");
            return;
        }
        
        Node temp = head;
        for (int i = 0; i < size; i++)
        {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("(head: " + head.val + ")");
    }
}

public class Main
{
    public static void main(String[] args) 
    {
        CircularLinkedList list = new CircularLinkedList();

        System.out.println("--- 1. Adding elements at head ---");
        list.addAtHead(10);
        list.addAtHead(20);
        list.addAtHead(30);
        list.addAtHead(40);
        
        System.out.print("Current List: ");
        list.display();

        System.out.println("\n--- 2. Deleting index 0 (Head) ---");
        list.deleteAtIndex(0);
        System.out.print("After deleting head: ");
        list.display();

        System.out.println("\n--- 3. Deleting index 2 (Tail) ---");
        list.deleteAtIndex(2);
        System.out.print("After deleting tail: ");
        list.display();

        System.out.println("\n--- 4. Deleting middle element ---");
        list.deleteAtIndex(1);
        System.out.print("After deleting middle element: ");
        list.display();

        System.out.println("\n--- 5. Deleting last remaining element ---");
        list.deleteAtIndex(0);
        System.out.print("Final List state: ");
        list.display();
    }
}
