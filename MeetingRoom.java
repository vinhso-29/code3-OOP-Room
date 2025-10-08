
package Code3_OOP_Room;
public  class MeetingRoom extends Room {
    private int Capacity;
    
    public MeetingRoom() {
        super();
    }

    public MeetingRoom(int Capacity) {
        this.Capacity = Capacity;
    }

    public int getCapacity() {
        return Capacity;
    }
    public void setCapacity(int Capacity) {
        this.Capacity = Capacity;
    }
    
    @Override
    public void addRoom() {
        super.addRoom();
        System.out.print("Enter capacity: ");
        Capacity = Integer.parseInt(sc.nextLine());
    }
    
     @Override
    public boolean updateRoom() {
        if (super.updateRoom()) {
            System.out.print("Update Capacity: ");
            Capacity = Integer.parseInt(sc.nextLine());
            return true;
        }
        return false;
}

    @Override
    public void displayDetails() {
        System.out.println("=== MEETINGR ROOM ===");
        super.displayDetails(); 
        System.out.println("Capacity: " + Capacity + ", Total Cost: " + calculateCost());
    }
    
    @Override
    public double calculateCost() {
        double cost = getBaseCost();
        if(Capacity > 50) 
            cost *= 1.2;
        return cost*calculateDaysOfStay();
    }
}
