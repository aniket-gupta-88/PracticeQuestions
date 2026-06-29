public class Services {}

//public
class FlightService{
    public String bookFlight(String user, String details){
        System.out.println(" -> [Flight Service] Flight reserved successfully.");
        return "FLIGHT-1092";
    }
    public void cancelFlight(String id) {
        System.out.println(" <- [Flight Service] Rollback: Flight " + id + " canceled.");
    }
}

//public
class HotelService{
    public String bookRoom(String user, String details){
        if("FAIL_HOTEL".equalsIgnoreCase(details)){
            throw new RuntimeException("Hotel Capacity Exhausted (Simulated Outage).");
        }
        System.out.println(" -> [Hotel Service] Hotel suite locked and booked.");
        return "HOTEL-8831";
    }
    public void cancelRoom(String id) {
        System.out.println(" <- [Hotel Service] Rollback: Hotel booking " + id + " canceled.");
    }
}

// CabService.java
class CabService {
    public String bookCab(String user, String details) {
        System.out.println(" -> [Cab Service] Private driver dispatched and scheduled.");
        return "CAB-4421";
    }
    public void cancelCab(String id) { System.out.println(" <- [Cab Service] Rollback: Cab reservation " + id + " canceled."); }
}

// PaymentService.java
class PaymentService {
    public boolean processPayment(String user, double amount) {
        System.out.println(" -> [Payment Service] Processing card charge of ₹" + amount);
        return true;
    }
    public void processRefund(String user, double amount) { System.out.println(" <- [Payment Service] Rollback: Issued refund of ₹" + amount); }
}

// NotificationService.java
class NotificationService {
    public void sendEmail(String user, String text) { System.out.println(" => [Notification] Email sent to " + user + ": " + text); }
}