import java.util.*;

class Node
{
    int data;
    Node next;
    
    Node(int data)
    {
        this.data = data;
        this.next = null;
    }
}

class Stack
{
    Node top;
    int size;
    Stack()
    {
        this.top = null;
        this.size = 0;
    }
    
    public void push(int data)
    {
        Node newNode = new Node(data);
        if (top == null)
        {
            top = newNode;
            size++;
            return;
        }
        newNode.next = top;
        top = newNode;
        size++;
    }
    
    public boolean is_empty()
    {
        return top == null;
    }
    
    public void pop()
    {
        if (is_empty())
        {
            System.out.println("Stack Underflow");
            return;
        }
        int ele = top.data;
        top = top.next;
        size--;
        System.out.println("Popped data is: " + ele);
    }
    
    public void display()
    {
        if (is_empty())
        {
            return;
        }
        Node curr = top;
        while (curr != null)
        {
            System.out.println(curr.data);
            curr = curr.next;
        }
    }
}

public class Main
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		Stack o = new Stack();
		while (true)
		{
		    int a = sc.nextInt();
		    if (a == -1)
		    {
		        break;
		    }
		    o.push(a);
		}
		o.display();
		o.pop();
		o.display();
	}
}
