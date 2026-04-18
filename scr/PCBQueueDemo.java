import java.util.*;

class PCB {
    int pid;
    PCB next;

    PCB(int pid) {
        this.pid = pid;
        this.next = null;
    }
}

class Queue {
    PCB front, rear;

    public void enqueue(int pid) {
        PCB newNode = new PCB(pid);
        if (rear == null) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }

    public PCB dequeue() {
        if (front == null) return null;

        PCB temp = front;
        front = front.next;

        if (front == null) rear = null;

        return temp;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void display(String message) {
        System.out.println(message);
        PCB current = front;
        while (current != null) {
            System.out.print(current.pid);
            if (current.next != null) System.out.print(", ");
            current = current.next;
        }
        System.out.println("\n");
    }
}

public class PCBQueueDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Queue readyQueue = new Queue();
        Queue waitQueue = new Queue();

        // Initial input
        System.out.println("Enter PIDs (enter -1 to stop):");
        boolean addToReady = true;

        while (true) {
            int pid = sc.nextInt();
            if (pid == -1) break;

            if (addToReady) {
                readyQueue.enqueue(pid);
            } else {
                waitQueue.enqueue(pid);
            }
            addToReady = !addToReady;
        }

        int choice;

        do {
            System.out.println("\nUtility Menu:");
            System.out.println("1. Move from Wait → Ready");
            System.out.println("2. Move from Ready → Wait");
            System.out.println("3. Run process (remove from Ready)");
            System.out.println("4. Display all processes");
            System.out.println("5. Display Ready Queue");
            System.out.println("6. Display Wait Queue");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    if (!waitQueue.isEmpty()) {
                        PCB pcb = waitQueue.dequeue();
                        readyQueue.enqueue(pcb.pid);
                    }
                    break;

                case 2:
                    if (!readyQueue.isEmpty()) {
                        PCB pcb = readyQueue.dequeue();
                        waitQueue.enqueue(pcb.pid);
                    }
                    break;

                case 3:
                    if (!readyQueue.isEmpty()) {
                        PCB pcb = readyQueue.dequeue();
                        System.out.println("Running process PID: " + pcb.pid);
                    }
                    break;

                case 4:
                    System.out.println("The processes on both queues are:");
                    readyQueue.display("");
                    waitQueue.display("");
                    break;

                case 5:
                    readyQueue.display("The processes on the ready queue are:");
                    break;

                case 6:
                    waitQueue.display("The processes on the wait queue are:");
                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}