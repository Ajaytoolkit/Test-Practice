package Test;

public class LinkedListOperations {

  private  int size;

    LinkedListOperations()
    {
       this.size=0;
    }

    Node head;
   public class Node
    {
        String data;
        Node next;
        Node(String data)
        {
            this.data = data;
            this.next= null;
            size++;
        }
    }

    public void addFirst(String data)
    {
        Node newNode = new Node(data);
        if (head == null)
        {
            head = newNode;
            return;
        }
       newNode.next = head;
       head= newNode;
    }
    public void addLast(String data)
    {
        Node newNode = new Node(data);
        if (head == null)
        {
            head = newNode;
            return;
        }

        Node currNode = head;

        while(currNode.next !=null)
        {
          currNode =currNode.next;
        }
        currNode.next = newNode;
    }

    public void printlist()
    {
        Node currNode = head;

        while (currNode != null)
        {
            System.out.print(currNode.data +" --> ");
            currNode = currNode.next;
        }
        System.out.println("null");
    }

    void deleteFirst()
    {
        if (head == null){
            System.out.println("List is empty");
            return;
        }
        size--;
         head = head.next;
    }

    void deleteLast()
    {
        if (head == null)
        {
            System.out.println("list is empty");
            return;
        }
        size--;

        if (head.next == null)
        {
            head=null;
            System.out.println("Node is deleted");
            return;
        }

        Node lastNode = head.next;
        Node secondLastNode = head;

        while (lastNode.next != null)
        {
            lastNode = lastNode.next;
            secondLastNode = secondLastNode.next;
        }
        secondLastNode.next = null;
    }

    int getSize()
    {
        return size;
    }
    public static void main(String[] args)
    {
        LinkedListOperations l = new LinkedListOperations();
        l.addFirst("a");
        l.addFirst("is");
        l.printlist();
        l.addLast("list");
        l.printlist();

        l.addFirst("This");
        l.printlist();

        l.deleteFirst();
        l.printlist();

        l.deleteLast();
        l.printlist();

        System.out.println(l.getSize());

        l.addFirst("a");
        System.out.println(l.getSize());
    }
}
