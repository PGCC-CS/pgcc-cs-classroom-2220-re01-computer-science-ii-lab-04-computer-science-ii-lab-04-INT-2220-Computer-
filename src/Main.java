import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        QueueImpLinkedList readyQueue = new QueueImpLinkedList();
        QueueImpLinkedList waitQueue = new QueueImpLinkedList();

        System.out.println("Enter PIDs. Enter a negative integer to stop.");
        int input = 0;
        int total = 0;
        while (true){
            input = scan.nextInt();
            if (input < 0){
                break;
            }
            if (total % 2 == 0){
                waitQueue.enqueue(input);
            }
            else if (total % 2 == 1){
                readyQueue.enqueue(input);
            }
            total++;
        }



        System.out.println("Utility Menu:\n" +
                "\n" +
                "         1.) Add a PCB to the Ready Queue - Current PID at the wait queue is ready to be processed, so move it to the end of the ready queue.\n" +
                "         2.) Add a PCB to the Wait Queue - Current PID at the ready queue requires other processes to be done before it is processed. so move it to the end of wait queue.\n" +
                "         3.) Run a process  - current PID at the ready queue is ready to be processed. so remove it from the ready queue.\n" +
                "         4.) Display all of the Processes\n" +
                "         5.) Display the Ready Queue\n" +
                "         6.) Display the Wait Queue\n" +
                "         7.) Exit\n" +
                "\n" +
                "         Please make a selection:");
        boolean running = true;
        while (running) {
            int choice = 0;
            while (choice == 0) {
                int num = scan.nextInt();
                if (num > 7 || num < 1) {
                    System.out.println("Enter an integer from 1-7");
                } else {
                    choice = num;
                }
            }
            switch (choice) {
                case 1:
                    System.out.println("Moving PID to Ready Queue for Processing...");
                    int waitPID = waitQueue.dequeue();
                    readyQueue.enqueue(waitPID);
                    System.out.println("\nPlease make another selection:");
                    break;


                case 2:
                    System.out.println("PID unable to be processed, moving to Wait Queue...");
                    int readyPID = readyQueue.dequeue();
                    waitQueue.enqueue(readyPID);
                    System.out.println("\nPlease make another selection:");
                    break;

                case 3:
                    System.out.println("Running process...");
                    readyQueue.dequeue();
                    System.out.println("\nPlease make another selection:");
                    break;

                case 4:
                    System.out.println("The processes on both queues are: ");
                    String str = (readyQueue.toString() + ", " + waitQueue.toString());
                    System.out.println(str);
                    System.out.println("\nPlease make another selection:");
                    break;

                case 5:
                    System.out.println("The processes on the ready queue is: ");
                    System.out.println(readyQueue);
                    System.out.println("\nPlease make another selection:");
                    break;

                case 6:
                    System.out.println("The processes on the wait queue is: ");
                    System.out.println(waitQueue);
                    System.out.println("\nPlease make another selection:");
                    break;

                case 7:
                    System.out.println("Thank you for using the Utility Menu");
                    running = false;
                    break;

            }

        }

    }
}

