/*
Create a Driver class called HotelDemo with instance variables like roomNumber, guestName, checkInDate, checkOutDate, and roomCharges.
Include methods like:
- bookRoom()
- cancelBooking()
- calculateCharges()
- displayReservationDetails()
Create a constructor for initialization.
Create a client class with main method to demonstrate the hotel system.*/

public class HotelDemoRunner {
    public static void main (String[] args){
        HotelDemo room1 = new HotelDemo(1, 20);
        room1.displayReservationDetails();
        room1.bookRoom("Manasvi", "02-10-2026", "02-15-2026");
        room1.displayReservationDetails();
        room1.bookRoom("Anand sir", "02-15-2026", "02-20-2026");
    }
}
