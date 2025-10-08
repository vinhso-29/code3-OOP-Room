
package Code3_OOP_Room;
import java.util.ArrayList;
public class RoomList {
    private final ArrayList<Room> roomlist = new ArrayList<>();
    
    public void addRoom(Room room) {
        roomlist.add(room);
    }
    
    public Room findRoomById(String id) {
        for(Room r : roomlist) {
            if(r.getId().equalsIgnoreCase(id))
                return r;
        }
        return null;
    }
    
    public boolean updateRoomById(String id) {
        Room r = findRoomById(id);
        if(r != null) {
            r.updateRoom();
            return true;
        }
        return false;
    }
    
    public boolean deleteRoomById(String id) {
        Room r = findRoomById(id);
        if(r != null) {
            roomlist.remove(r);
            return true;
        }
        return false;
    }
    
    public void displayAllRoom() {
        if(roomlist.isEmpty()) 
            System.out.println("No room available");
        else for(Room r : roomlist)
            r.displayDetails();
    }
    
    public Room findMostExpensiveRoom() {
        if(roomlist.isEmpty())
            return null;
        Room max = roomlist.get(0);
        for(Room r : roomlist) {
            if(r.calculateCost() > max.calculateCost()) 
                max = r;
        }
        return max;
    }
    
    public void countRoom() {
        int meetingCount = 0, bedCount = 0;
        for(Room r : roomlist) {
            if(r instanceof MeetingRoom) 
                meetingCount++;
            else if(r instanceof BedRoom) 
                bedCount++;
        }
        System.out.println("Total Meeting Room: " + meetingCount + ", Total bed room: " + bedCount);
    }
}
