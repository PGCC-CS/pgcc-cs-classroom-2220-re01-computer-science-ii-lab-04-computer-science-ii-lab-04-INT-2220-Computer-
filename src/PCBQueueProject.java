import java.util.Scanner;

public class PCBQueueProject {

    // PCB node (reps a single process w/ node in quenyue ??
    static class PCB {
        int pid;
        PCB next;

        public PCB(int pid) {
            this.pid = pid;
            this.next = null;
        }
    }

    // Queue class
    //    // Implements a linked queue using PCB nodes
    static class PCBQueue {
        private PCB front;
        private PCB rear;

        public boolean isEmpty() {
            return front == null;
        }

        //        // Add a new PCB to the back of the queue
        public void enqueue(int pid) {
            PCB newNode = new PCB(pid);

            if (isEmpty()) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }
//        // Remove and return the PCB at the front of the queue



        public PCB dequeue() {
            if (isEmpty()) {
                return null;
            }

            PCB temp = front;
            front = front.next;

            if (front == null) {
                rear = null;
            }

            temp.next = null;
            return temp;
        }
        // Add an existing PCB node to the rear of the queue
        public void enqueuePCB(PCB pcb) {
            if (pcb == null) {
                return;
            }

            pcb.next = null;

            if (isEmpty()) {
                front = rear = pcb;
            } else {
                rear.next = pcb;
                rear = pcb;
            }
        }

        public void displayQueue(String message) {
            System.out.println(message);

            if (isEmpty()) {
                System.out.println("Queue is empty.");
                return;
            }

            PCB current = front;
            while (current != null) {
                System.out.print(current.pid);
                if (current.next != null) {
                    System.out.print(", ");
                }
                current = current.next;
            }
            System.out.println();
        }
        // Displays tbe queue with out thef label
        public void displayWithoutLabel() {
            PCB current = front;
            boolean first = true;

            while (current != null) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(current.pid);
                first = false;
                current = current.next;
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        PCBQueue readyQueue = new PCBQueue();
        PCBQueue waitQueue = new PCBQueue();

        populateInitialQueues(input, readyQueue, waitQueue);

        int choice;
        do {
            displayMenu();
            choice = getMenuChoice(input);

            switch (choice) {
                case 1:
                    moveWaitToReady(waitQueue, readyQueue);
                    break;
                case 2:
                    moveReadyToWait(readyQueue, waitQueue);
                    break;
                case 3:
                    runProcess(readyQueue);
                    break;
                case 4:
                    displayAllProcesses(readyQueue, waitQueue);
                    break;
                case 5:
                    displayReadyQueue(readyQueue);
                    break;
                case 6:
                    displayWaitQueue(waitQueue);
                    break;
                case 7:
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid selection. Please choose a number from 1 to 7.");
            }

        } while (choice != 7);

        input.close();
    }

    // Method to populate the queues in alternating fashion
    public static void populateInitialQueues(Scanner input, PCBQueue readyQueue, PCBQueue waitQueue) {
        boolean addToWait = true;
        String choice;

        System.out.println("Enter initial PIDs to populate the queues.");

        do {
            int pid = getValidPID(input);

            if (addToWait) {
                waitQueue.enqueue(pid);
                System.out.println("PID " + pid + " added to the Wait Queue.");
            } else {
                readyQueue.enqueue(pid);
                System.out.println("PID " + pid + " added to the Ready Queue.");
            }

            addToWait = !addToWait;

            System.out.print("Do you want to enter another PID? (y/n): ");
            choice = input.next();
        } while (choice.equalsIgnoreCase("y"));
    }

    // Method to get a valid positive PID
    public static int getValidPID(Scanner input) {
        int pid;

        while (true) {
            System.out.print("Enter a positive integer PID: ");
            if (input.hasNextInt()) {
                pid = input.nextInt();
                if (pid > 0) {
                    return pid;
                } else {
                    System.out.println("PID must be a positive integer.");
                }
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                input.next();
            }
        }
    }

    // Method to display the menu
    public static void displayMenu() {
        System.out.println("\n          Utility Menu:");
        System.out.println("     1.) Add a PCB to the Ready Queue");
        System.out.println("     2.) Add a PCB to the Wait Queue");
        System.out.println("     3.) Run a process");
        System.out.println("     4.) Display all of the Processes");
        System.out.println("     5.) Display the Ready Queue");
        System.out.println("     6.) Display the Wait Queue");
        System.out.println("     7.) Exit");
        System.out.print("\nPlease make a selection: ");
    }

    // Method to get valid menu choice
    public static int getMenuChoice(Scanner input) {
        while (!input.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number from 1 to 7.");
            input.next();
            System.out.print("Please make a selection: ");
        }
        return input.nextInt();
    }

    // Option 1
    public static void moveWaitToReady(PCBQueue waitQueue, PCBQueue readyQueue) {
        if (waitQueue.isEmpty()) {
            System.out.println("Wait Queue is empty. No PCB to move.");
        } else {
            PCB movedPCB = waitQueue.dequeue();
            readyQueue.enqueuePCB(movedPCB);
            System.out.println("PID " + movedPCB.pid + " moved from Wait Queue to Ready Queue.");
        }
    }

    // Option 2
    public static void moveReadyToWait(PCBQueue readyQueue, PCBQueue waitQueue) {
        if (readyQueue.isEmpty()) {
            System.out.println("Ready Queue is empty. No PCB to move.");
        } else {
            PCB movedPCB = readyQueue.dequeue();
            waitQueue.enqueuePCB(movedPCB);
            System.out.println("PID " + movedPCB.pid + " moved from Ready Queue to Wait Queue.");
        }
    }

    // Option 3
    public static void runProcess(PCBQueue readyQueue) {
        if (readyQueue.isEmpty()) {
            System.out.println("Ready Queue is empty. No process to run.");
        } else {
            PCB ranPCB = readyQueue.dequeue();
            System.out.println("Process with PID " + ranPCB.pid + " has been run and removed from the Ready Queue.");
        }
    }

    // Option 4
    public static void displayAllProcesses(PCBQueue readyQueue, PCBQueue waitQueue) {
        System.out.println("The processes on both queues are:");

        boolean readyEmpty = readyQueue.isEmpty();
        boolean waitEmpty = waitQueue.isEmpty();

        if (readyEmpty && waitEmpty) {
            System.out.println("Both queues are empty.");
        } else {
            readyQueue.displayWithoutLabel();
            if (!readyEmpty && !waitEmpty) {
                System.out.print(", ");
            }
            waitQueue.displayWithoutLabel();
            System.out.println();
        }
    }

    // Option 5
    public static void displayReadyQueue(PCBQueue readyQueue) {
        readyQueue.displayQueue("The processes on the ready queue are:");
    }

    // Option 6
    public static void displayWaitQueue(PCBQueue waitQueue) {
        waitQueue.displayQueue("The processes on the wait queue are:");
    }
}