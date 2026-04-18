/**
 * THis class implements the IPCB interface and adds the PCBs to the queues
 */

public class PCBQueue implements IPCB
{

    //implementing a private node class to implement the Queue as a linked list implementation
    private class Node
    {
        PCB data;
        Node next;

        public Node(PCB data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    //constructor
    public PCBQueue() {
        head = null;
        tail = null;
        size = 0;
    }

    //implementing methods

    /**
     * enqueue
     * creating a new node of type PCB
     * assigning it to both head and tail if queue is empty
     * else setting new node to be added to tail
     * augmenting the size by 1 after each enqueue
     * @param pcb: PCB to be enqueued
     */
    @Override
    public void enqueue(PCB pcb) {
        Node newNode = new Node(pcb);

        if (isEmpty()) {
            head = tail = newNode;
        }
        else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    /**
     * dequeue
     * returning null if queue is empty
     * else
     * @return PCB
     */
    @Override
    public PCB dequeue() {
        if (isEmpty()) {
            return null;
        }

        PCB removedPCB = head.data;
        head = head.next;

        size--;
        return removedPCB;
    }

    /**
     * peek
     * see first PCB in queue
     * @return PCB
     */
    @Override
    public PCB peek() {
        if (isEmpty()) {
            return null;
        }
        else {
            return head.data;
        }
    }

    /**
     * isEmpty
     * check if queue is empty
     * @return boolean value if queue is empty
     */
    @Override
    public boolean isEmpty() {
        return head == null;
    }

    /**
     * size
     * @return size of queue
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * display
     * display PCBs in queue
     */
    @Override
    public void display() {
        if (isEmpty()) {
            System.out.println("PCB Queue is empty");
        }

        Node currentPCB = head;
        while (currentPCB != null) {
            System.out.print(currentPCB.data + " ");
            currentPCB = currentPCB.next;
        }
    }
}
