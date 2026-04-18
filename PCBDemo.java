/**
 * this class contains the main method and implements the functionalities in the other classes
 */

import java.util.Scanner;

public class PCBDemo
{
    public static void main(String[] args)
    {
        //new scanner object to collect input from user via keyboard
        Scanner scanner = new Scanner(System.in);

        //creation of two queues
        PCBQueue readyQueue = new PCBQueue();
        PCBQueue waitQueue = new PCBQueue();

        System.out.println("Enter PCB IDs (PIDs) of all PCBs you have, each followed by pressing the enter key\n" +
                "Enter -1 when you have no more PCBs");

        //declaring a checker variable to be used for alternate populating of two queues simultaneously
        //will augment checker below so that alternate populating can work
        int checker = 1;

        //while loop to run till breakout condition value is input
        while (true) {

            //try and catch block to catch I/O exceptions to prevent program crashing
            try {
                System.out.print("Enter PID: ");

                int pid = scanner.nextInt();

                //sentinel value to stop input of PIDs
                if (pid == -1) {
                    break;
                }
                PCB pcb = new PCB(pid);

                //adding PCB to readyQueue only when checker is odd
                //else adding to waitQueue
                if (checker%2 != 0) {
                    readyQueue.enqueue(pcb);
                }
                else {
                    waitQueue.enqueue(pcb);
                }

                //augmenting checker
                checker+=1;
            }

            //catch clause
            catch (Exception e) {
                System.out.println("Invalid input. Enter only positive numeric values as PID");
                scanner.nextLine();
            }
        }

        //initializing menuChoice to 0 for do-while loop
        int menuChoice = 0;

        do {
            System.out.print("""
                    
                    Utility Menu
                    1.) Add a PCB to the Ready Queue - Current PID at the wait queue is ready to be processed
                    2.) Add a PCB to the Wait Queue - Current PID at the ready queue requires other processes to be done before it is processed
                    3.) Run a process  - current PID at the ready queue is ready to be processed. so remove it from the ready queue.
                    4.) Display all of the Processes
                    5.) Display the Ready Queue
                    6.) Display the Wait Queue
                    7.) Exit
                    
                    Please make a selection
                    """);

            //try-catch block to deal with exceptions and handle invalid input to prevent program crashing
            try {

                //collecting menu choice from user via keyboard
                menuChoice = scanner.nextInt();

                //switch statement with code blocks in {} to allow reuse of variable name pcb in all cases
                switch (menuChoice) {

                    case 1:
                    {
                        //adding from waitQueue to readyQueue
                        PCB pcb = waitQueue.dequeue();
                        if (pcb == null) {
                            System.out.println("Wait queue is empty");
                        } else {
                            readyQueue.enqueue(pcb);
                            System.out.println("Successfully moved PCB " + pcb.getPID() + " to ready queue");
                        }
                        break;
                    }
                    case 2:
                    {
                        //adding from readyQueue to waitQueue
                        PCB pcb = readyQueue.dequeue();
                        if (pcb == null) {
                            System.out.println("Ready queue is empty");
                        }
                        else {
                            waitQueue.enqueue(pcb);
                            System.out.println("Successfully moved PCB " + pcb.getPID() + " to wait queue");
                        }
                        break;
                    }

                    case 3:
                    {
                        //processing (removing) PCB from ready queue
                        PCB pcb = readyQueue.dequeue();
                        if (pcb == null) {
                            System.out.println("Ready queue is empty");
                        }
                        else {
                            System.out.println("Processing PCB " + pcb.getPID());
                        }
                        break;
                    }

                    case 4:
                    {
                        //displaying all processes
                        System.out.println("The processes on both queues are:");
                        readyQueue.display();
                        waitQueue.display();
                        break;
                    }
                    case 5:
                    {
                        //ready queue
                        System.out.println("The processes on the ready queue are:");
                        readyQueue.display();
                        break;
                    }
                    case 6:
                    {
                        //wait queue
                        System.out.println("The processes on the wait queue are:");
                        waitQueue.display();
                        break;
                    }
                    case 7:
                    {
                        //exit
                        System.out.println("Exit Successful");
                        break;
                    }

                    //default case
                    default:
                        System.out.println("Enter a valid choice");
                        break;
                }
            }

            //catch clause
            catch (Exception e) {
                System.out.println("Invalid Input. Enter only a valid choice");
                scanner.nextLine();
            }
        }

        //while part of do-while loop
        while (menuChoice!=7);
    }
}
