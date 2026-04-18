import java.util.EmptyStackException;

public class QueueImpLinkedList implements QueueInterface{
    class PCB {
        int data;
        PCB next;

        public PCB(int data) {
            this.data = data;
            this.next = null;
        }
    }
    private PCB front;
    private PCB rear;
    private int size;

    @Override
    public void enqueue(int b){
        PCB newPCB = new PCB(b);
        if (rear == null){
            front = rear = newPCB;
        }
        else{
            rear.next = newPCB;
            rear = newPCB;
        }
        size++;
    }
    @Override
    public int dequeue(){
        if (isEmpty()){
            throw new EmptyStackException();
        }
        else{
            int b = front.data;
            front = front.next;
            if (front == null){
                rear = null;
            }
            size--;
            return b;
        }

    }
    @Override
    public int peek(){
        if(isEmpty()){
            throw new EmptyStackException();
        }
        else{
            return front.data;
        }
    }
    @Override
    public boolean isEmpty(){
        if (front == null){
            return true;
        }
        else{
            return false;
        }
    }
    public String toString(){
        String array = "";
        PCB temp = front;
        int count = 0;
        while (count < size){
            array = (array + temp.data + ", ");
            temp = temp.next;
            count++;
        }
        array = array.substring(0, array.lastIndexOf(", ")) + "";
        return array;
    }
//    public String toString(boolean end) {
//        String array = "";
//        PCB temp = front;
//        int count = 0;
//        while (count < size) {
//            array = (array + temp.data + ", ");
//            temp = temp.next;
//            count++;
//        }
//        if (end) {
//            array = array.substring(0, array.lastIndexOf(", ")) + ".";
//        }
//        return array;
//    }
    public int getSize() {
        return size;
    }
}