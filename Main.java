package hotel;
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        Room r1=new Room("100",200.0,false);
        Room r2= new Room("101",150.0,true);
        Room r3= new Room();
        System.out.print("Input number for the room number 3= ");
        r3.setRoomNumber(scanner.nextLine());
        System.out.print("Input the price for per night= ");
        r3.setPricePerNight(scanner.nextDouble());
        r3.setFreeRoom(false);
        Room[] rooms={r1, r2, r3};
        System.out.println("before booking: ");
        for(Room r : rooms){
            System.out.println(r.getRoomNumber() + " price:"+r.getPricePerNight()+" not free" + r.isFreeRoom());
        }
        r1.bookRoom();
        System.out.println("Total for 3 nights: "+ r1.getTotalPrice(3));
        System.out.println("After booking: ");
        System.out.println(r1.getRoomNumber()+" not free"+ r1.isFreeRoom());
        Guest g1= new Guest("Ali",3,false);
        System.out.println("Guest"+ g1.getName()+ "before vip:"+ g1.getPrice(100.0));
        g1.makeVip();
        System.out.println("Guest"+ g1.getName()+ " after vip:"+ g1.getPrice(100.0));
        Booking b1= new Booking("B-1",2,false);
        System.out.println("Booking"+b1.getCode()+" sum: "+ b1.total(100.0)+" paid:"+b1.isPaid());
        b1.pay();
        System.out.println("Booking "+ b1.getCode()+"after payment: "+ b1.isPaid());
        System.out.println("Total rooms: "+ Room.getTotalRooms());
        scanner.close();
    }
}
