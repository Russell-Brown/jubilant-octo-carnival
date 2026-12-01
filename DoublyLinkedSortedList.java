//TODO needs more comments
public class DoublyLinkedSortedList implements DoublyLinkedSortedListInterface
{
    private Node head;
    private Node tail;
    private int size;

    @Override
    public Node getFirst() { return head; }

    @Override
    public Node getLast() { return tail; }

    public int size() { return size; }

    //Checks if head exists, if not, sets new node as the head. If it does,
    // sorts through the linkedlist and inserts the new node in order.
    @Override
    public void insert(HurricaneRowData newValue)
    {
        Node newNode = new Node(newValue);
        size++;

        if (head == null)
        {
            head = tail = newNode;
            return;
        }

        // Find the first node whose value is greater than newValue
        Node current = head;
        while (current != null && current.getValue().compareTo(newValue) <= 0)
        {
            current = current.getNext();
        }

        if (current == null)
        {
            newNode.setPrevious(tail);
            tail.setNext(newNode);
            tail = newNode;
        }
        else if (current == head)
        {
            newNode.setNext(head);
            head.setPrevious(newNode);
            head = newNode;
        }
        else
        {
            Node before = current.getPrevious();
            newNode.setPrevious(before);
            newNode.setNext(current);
            before.setNext(newNode);
            current.setPrevious(newNode);
        }
    }

    //Removes a node and relinks the node ahead and node before the removed node.
    @Override
    public Node remove(HurricaneRowData toRemove)
    {
        Node current = head;
        while (current != null && !current.getValue().equals(toRemove))
        {
            current = current.getNext();
        }

        if (current == null)
        {
            return null;
        }

        Node before = current.getPrevious();
        Node after = current.getNext();

        if (before == null) head = after;
        else before.setNext(after);

        if (after == null) tail = before;
        else after.setPrevious(before);

        current.setNext(null);
        current.setPrevious(null);
        size--;
        return current;
    }

    //Cycles through entire linked list and appends each to a returned string
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Node n = head; n != null; n = n.getNext()) {
            sb.append(n).append("\n");
        }
        return sb.toString();
    }

    //Test to make sure that the remove() is working properly.
    public static boolean testRemoveRelinksNeighbors() {
        DoublyLinkedSortedList list = new DoublyLinkedSortedList();
        HurricaneRowData low = new HurricaneRowData(1990, 90, 8, 3, 1);
        HurricaneRowData mid = new HurricaneRowData(1995, 95, 9, 5, 2);
        HurricaneRowData high = new HurricaneRowData(2000, 100, 10, 4, 2);
        list.insert(low);
        list.insert(mid);
        list.insert(high);

        Node removed = list.remove(mid);

        if (removed == null) {
            return false;
        }

        if (list.size() != 2) {
            return false;
        }

        if (list.getFirst().getNext() != list.getLast()) {
            return false;
        }

        if (list.getLast().getPrevious() != list.getFirst())
        {
            return false;
        }

        return list.remove(mid) == null;
    }

    //test to make sure insert is sorting properly.
    public static boolean testInsertKeepsSorted()
    {
        DoublyLinkedSortedList list = new DoublyLinkedSortedList();
        list.insert(new HurricaneRowData(2000, 100, 10, 4, 2));
        list.insert(new HurricaneRowData(1990, 90, 8, 3, 1));
        list.insert(new HurricaneRowData(1995, 95, 9, 5, 2));

        if (list.size() != 3)
        {
            return false;
        }

        Node current = list.getFirst();

        while (current.hasNext())
        {
            if (current.getValue().compareTo(current.getNext().getValue()) > 0)
            {
                return false;
            }
            current = current.getNext();
        }

        return current == list.getLast();
    }

    //Cycles through the list and returns true if the handed value is present.
    public boolean contains(HurricaneRowData value)
    {
        for (Node n = head; n != null; n = n.getNext()) {
            if (n.getValue().equals(value)) {
                return true;
            }
        }
        return false;
    }

    //Same as above, but returns the node containing the searched value.
    public Node getByValue(HurricaneRowData value)
    {
        if (contains(value)) {
            for (Node n = head; n != null; n = n.getNext()) {
                if (n.getValue().equals(value)) {
                    return n;
                }
            }
        }
        return null;
    }
}