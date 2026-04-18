public interface QueueInterface{
    void enqueue(int var);
    int dequeue();
    int peek();
    boolean isEmpty();
}
