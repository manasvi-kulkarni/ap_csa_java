public class HotelDemo {
    //instance variables
    private int roomNumber;
    private String guestName;
    private String checkInDate;
    private String checkOutDate;
    private double roomCharges;
    private boolean isBooked;

    //constructor
    public HotelDemo(int n, double r){
        roomNumber = n;
        roomCharges = r;
    }

    //method
    public void displayReservationDetails(){
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Guest name: " + (isBooked ? guestName : "No Guests"));
        System.out.println("Check in Date: " + (isBooked ? checkInDate: "No date yet"));
        System.out.println("Check out Date: " + (isBooked ? checkOutDate: "No check out date yet"));
        System.out.println("Room Charges: " + roomCharges);
    }
    public void bookRoom(String guestName, String checkInDate, String checkOutDate){
       if (isBooked == false){
        this.guestName = guestName;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.isBooked = true;
        System.out.println("This room has been successfully booked for " + guestName + ".");
       }
       else{
        System.out.println("Sorry, but this room is already booked. PLease ty bookiing another room.");
       }
    }
}
