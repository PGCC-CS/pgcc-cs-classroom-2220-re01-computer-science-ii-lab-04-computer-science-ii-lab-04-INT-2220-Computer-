class PCB {
    int pid;
    PCB next;

    public PCB(int pid){
        this.pid = pid;
        this.next= null;
    }
}

//List Creation
class Queue {
    PCB front, rear;

    public Queue() {
        front = rear = null;
    }
    //Back of list
    public void BackQueue(int pid){
        PCB KeyBlade = new PCB(pid);
        if (rear == null) {
            front = rear = KeyBlade;
            return;
        }
        rear.next = KeyBlade;
        rear = KeyBlade;
    }
    //Ability to remove from the front
    public PCB FrontQueue() {
        if (front == null){
            return null;
        }
        PCB Riku = front;
        front = front.next;

        if (front==null){
            rear = null;
        }
        return Riku;
    }
    //Visual Output
    public void QueueDisplay(){
        if (front==null){
            System.out.println("Queue is empty");

        }

        PCB WayToDawn = front;
        while (WayToDawn != null){
            System.out.print(WayToDawn.pid + " ");
            WayToDawn = WayToDawn.next;
            }
        System.out.println ();
        }


}