/**
 * Interface for PCBQueue to implement
 * I will put methods that can be useful in the queue, but not all will be used
 */

public interface IPCB
{
    void enqueue(PCB pcb);

    PCB dequeue();

    PCB peek();

    boolean isEmpty();

    int size();

    void display();
}
