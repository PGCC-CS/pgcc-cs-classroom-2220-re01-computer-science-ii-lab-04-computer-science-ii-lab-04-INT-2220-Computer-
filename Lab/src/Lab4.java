import java.util.Scanner;

public class Lab4 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int select;
        Queue starter = new Queue(); //this is for running
        Queue waiter = new Queue(); //this is for waiting

        boolean Sora = true;
        System.out.println("You will enter your PIDs to stop enter -1");
        while (true) {
            System.out.print("Enter PID: ");
            int pid = scan.nextInt();

            //-1 breaks
            if (pid == -1) break;

            //to swap between queues so both sides have data in them
            if(Sora){
                starter.BackQueue(pid);
            }else {
                waiter.BackQueue(pid);
            }
            Sora = !Sora;
        }
        do {
            //Main Menu
            System.out.println("\n1. Move Wait to Ready");
            System.out.println("2. Move Ready to Wait");
            System.out.println("3. Run Process");
            System.out.println("4. Display All");
            System.out.println("5. Display Ready");
            System.out.println("6. Display Wait");
            System.out.println("7. Exit");

            System.out.print("Choice: ");
            select = scan.nextInt();

            switch (select){
                //This to move wait to the ready queue
                case 1:
                    PCB wait = waiter.FrontQueue();
                    if (wait != null){
                        starter.BackQueue(wait.pid);
                        System.out.println("Moved " + wait.pid);
                    }else{
                        System.out.println("This wait queue is empty");
                    }break;
                case 2:
                    PCB start = starter.FrontQueue();
                    if (start != null){
                        waiter.BackQueue(start.pid);
                        System.out.println("Moved " + start.pid);
                    }else{
                        System.out.println("This ready queue is empty");
                    }break;
                case 3:
                    PCB run = starter.FrontQueue();
                    if (run != null){
                        System.out.println("Running " + run.pid);
                    } else {
                        System.out.println("Ready queue empty");
                    }
                    break;
                //Display for both lists/queuee
                case 4:
                    System.out.print("ready: ");
                    starter.QueueDisplay();

                    System.out.print("wait: ");
                    waiter.QueueDisplay();
                    break;
                case 5:
                    System.out.print("ready: ");
                    starter.QueueDisplay();
                    break;
                case 6:
                    System.out.print("wait: ");
                    waiter.QueueDisplay();
                    break;
                case 7:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Unable to Select");
            }

        }while (select !=7);
        scan.close();
    }
}
