
package Code3_OOP_Room;
import java.util.Scanner;
public class Processor {
    public static void main(String[] args) {
        RoomList rl = new RoomList();
        try (Scanner sc = new Scanner(System.in)) {
            int choice;
            
            do{
                System.out.println("===== MENU =====");
                System.out.println("1. Add a new meeting room");
                System.out.println("2. Add a new bed room");
                System.out.println("3. Update a room by ID");
                System.out.println("4. Delete a room by ID");
                System.out.println("5. Find a room by ID");
                System.out.println("6. Display all room");
                System.out.println("7. Find the most expensive room");
                System.out.println("8. Count total Meeting & bed rooms");
                System.out.println("0. Exit");
                System.out.print("Your Choice");
                choice = Integer.parseInt(sc.nextLine());
                
                switch(choice) {
                    case 1 -> {
                        MeetingRoom mr = new MeetingRoom();
                        mr.addRoom();
                        rl.addRoom(mr);
                    }
                        
                    case 2 -> {
                        BedRoom br = new BedRoom() {};
                        br.addRoom();
                        rl.addRoom(br);
                    }
                        
                    case 3 -> {
                        System.out.print("Enter ID to update: ");
                        rl.updateRoomById(sc.nextLine());
                    }
                        
                    case 4 -> {
                        System.out.print("Enter ID to delete: ");
                        if(!rl.deleteRoomById(sc.nextLine()))
                            System.out.println("Delete successfully.");
                        else
                            System.out.println("Room not found.");
                    }
                        
                    case 5 -> {
                        System.out.print("Enter ID to find: ");
                        Room found = rl.findRoomById(sc.nextLine());
                        if(found != null)
                            found.displayDetails();
                        else
                            System.out.println("Room not found");
                    }
                        
                    case 6 -> rl.displayAllRoom();
                        
                    case 7 -> {
                        Room max = rl.findMostExpensiveRoom();
                        if(max != null){
                            System.out.println("Most expensive room: ");
                            max.displayDetails();
                        } else
                            System.out.println("No rooms available.");
                    }
                        
                    case 8 -> rl.countRoom();
                        
                    case 0 -> System.out.println("Goodbye!");
                        
                    default -> System.out.println("Invalid choice!");
                }
            }while(choice != 0);
        }
    }
}
