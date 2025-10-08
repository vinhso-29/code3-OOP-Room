
package Code3_OOP_Room;
import java.util.*;
import java.text.*;
public abstract class Room implements IRoom {
    private String id;
    private String name;
    private double baseCost;
    private Date checkinDate;
    private Date checkoutDate;

    static final Scanner sc = new Scanner(System.in);
    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    
    public Room(){
    }

    public Room(String id, String name, double baseCost, Date checkinDate, Date checkoutDate) {
        this.id = id;
        this.name = name;
        this.baseCost = baseCost;
        this.checkinDate = checkinDate;
        this.checkoutDate = checkoutDate;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    
    public double getBaseCost() {
        return baseCost;
    }
    public void setBaseCost(double baseCost) {
        this.baseCost = baseCost;
    }

    public Date getCheckinDate() {
        return checkinDate;
    }
    public void setCheckinDate(Date checkinDate) {
        this.checkinDate = checkinDate;
    }

    public Date getCheckoutDate() {
        return checkoutDate;
    }
    public void setCheckoutDate(Date checkoutDate) {
        this.checkoutDate = checkoutDate;
    }
    
    @Override
    public void addRoom() {
        try{            
            System.out.print("Enter ID:" );
            id = sc.nextLine();
            System.out.print("Enter name:" );
            name = sc.nextLine();
            System.out.print("Enter base cost:" );
            baseCost = Double.parseDouble(sc.nextLine());
            System.out.print("Enter Check-in date(dd-MM-yyyy): ");
            checkinDate = sdf.parse(sc.nextLine());
            System.out.print("Enter Check-out date(dd-MM-yyyy): ");
            checkoutDate = sdf.parse(sc.nextLine());
        } catch(NumberFormatException | ParseException e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }
    
    @Override
    public boolean updateRoom() {
        try{            
            System.out.print("Enter ID:" );
            id = sc.nextLine();
            System.out.print("Enter name:" );
            name = sc.nextLine();
            System.out.print("Enter base cost:" );
            baseCost = Double.parseDouble(sc.nextLine());
            System.out.print("Enter Check-in date(dd-MM-yyyy): ");
            checkinDate = sdf.parse(sc.nextLine());
            System.out.print("Enter Check-out date(dd-MM-yyyy): ");
            checkoutDate = sdf.parse(sc.nextLine());
        } catch(NumberFormatException | ParseException e) {
            System.out.println("update failed: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public void displayDetails() {
        System.out.println("ID: " + id +
                           ", Name: " + name + 
                           ", BaseCost: " + baseCost + 
                           ", Check-in Date: " + sdf.format(checkinDate) + 
                           ", Check-out Date: " + sdf.format(checkoutDate) +    
                           ", Days of stay: " + calculateDaysOfStay());
    }

    public int calculateDaysOfStay () {
        long diff = (checkinDate.getTime() - checkoutDate.getTime());
        return (int)(diff / (1000*60*60*24));
    }
    
    @Override
    public abstract double calculateCost();
}
