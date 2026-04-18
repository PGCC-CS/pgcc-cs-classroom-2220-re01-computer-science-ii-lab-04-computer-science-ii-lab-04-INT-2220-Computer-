/**
 * PCB class
 * this class is the blueprint for creating a new PCB
 */

public class PCB
{
    //PCB ID
    private int PID;

    //constructor
    public PCB(int PID) {
        this.PID = PID;
    }

    //overriding toString method to return string value of PID
    @Override
    public String toString() {
        return String.valueOf(PID);
    }


    //getter and setter
    public int getPID() {
        return PID;
    }

    public void setPID(int PID) {
        this.PID = PID;
    }
}
