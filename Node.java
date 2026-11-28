public class Node
{
    private HurricaneRowData value;
    private Node prev;
    private Node next;

    public Node(HurricaneRowData v)
    {
        this.value = v;
    }

    public HurricaneRowData getValue()
    {
        return this.value;
    }

    public boolean hasNext()
    {
        return this.next != null;
    }

    public void setNext(Node n)
    {
        this.next = n;
    }

    public Node getNext()
    {
        return this.next;
    }

    public boolean hasPrevious()
    {
        return this.prev != null;
    }

    public void setPrevious(Node n)
    {
        this.prev = n;
    }

    public Node getPrevious()
    {
        return this.prev;
    }

    @Override
    public String toString()
    {
        return value.toString();
    }
}