
import java.util.*;

class Node{
    int data;
    Node next;
    Node(int x)
    {
        data=x;
        next=null;
    }
}
class Queue{
    Node front=null;
    Node rear=null;
    
    
    public void push(int x)
    {
        Node newnode=new Node(x);
        if(front==null)
        {
            front=rear=newnode;
        }
        else{
            rear.next=newnode;
            rear=newnode;
        }
    }
    
    public void pop(){
        if(!isEmpty())
        {
            front=front.next;
        }
        
        if(front==null)
        {
            rear=null;
        }
    }
    
    public boolean isEmpty(){
        return front==null;
    }
    
    public void display(){
        Node temp=front;
        while(temp!=null)
        {
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    public void peek(){
        System.out.println(front.data);
    }
    
}
public class Main
{
	public static void main(String[] args) {
	Queue q=new Queue();
	q.push(10);
	q.push(20);
	q.push(30);
	q.push(40);
	
	q.pop();
	q.display();
	
	q.peek();
	}
}
