package hotel;
public class Room {
    private static int totalRooms=0;
    private double pricePerNight;
    private String roomNumber;
    private boolean freeRoom;
    public Room(){
        totalRooms++;
    }
    public Room(String roomNumber, double pricePerNight, boolean freeRoom){
        this.roomNumber=roomNumber;
        this.pricePerNight=pricePerNight;
        this.freeRoom=freeRoom;
        totalRooms++;
    }
    public static int getTotalRooms(){
        return totalRooms;
    }
    public String getRoomNumber(){
        return roomNumber;
    }
    public void setRoomNumber(String roomNumber){
        this.roomNumber=roomNumber;
    }
    public double getPricePerNight(){
        return pricePerNight;
    }
    public void setPricePerNight(double pricePerNight){
        if(pricePerNight>0){
            this.pricePerNight=pricePerNight;
        }
    }
    public boolean isFreeRoom(){
        return freeRoom;
    }
    public void setFreeRoom(boolean freeRoom){
        this.freeRoom=freeRoom;
    }
    public double getTotalPrice(int nights){
        return pricePerNight * nights;
    }
    public void bookRoom(){
        freeRoom=true;
    }
}
