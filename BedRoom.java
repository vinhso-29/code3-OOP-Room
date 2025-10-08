
package Code3_OOP_Room;
public class BedRoom extends Room {
    private int numberOfBeds;

    public BedRoom() {
    }
    
    public BedRoom(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }
    public void setNumberOfBeds(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }
    
    @Override
    public void addRoom() {
        super.addRoom();
        System.out.print("Enter number of beds: ");
        numberOfBeds = Integer.parseInt(sc.nextLine());
    }

    @Override
    public boolean updateRoom() {
        if(super.updateRoom()) {
            System.out.print("Update number of beds: ");
            numberOfBeds = Integer.parseInt(sc.nextLine());
            return true;
        }
        return false;
    }
    
    @Override
    public void displayDetails() {
        System.out.println("=== BED ROOM ===");
        super.displayDetails();     
        System.out.println("Number of beds: " + numberOfBeds + ", Total cost: " + calculateCost());
    }

    
    @Override
    public double calculateCost() {
        double cost = getBaseCost();
        if(numberOfBeds >= 3) 
            cost *= 1.1;
        return cost * calculateDaysOfStay();
    }
}
