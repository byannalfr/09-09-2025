package byannalfr;

public class car {
    int numDoors;
    boolean isElectric;

    //constructor
    public car() {
        numDoors = 4;
        isElectric = false;
    }

    //
    public car(int numDoors, boolean isElectric) {
        this.numDoors = numDoors;
        this.isElectric = isElectric;
    }
    public void infoCar() {
        System.out.println(" Number of Doors : "+ numDoors);
        System.out.println("Is Electric : "+ isElectric);
    }

    public void displayInfo() {
        
    }
}
