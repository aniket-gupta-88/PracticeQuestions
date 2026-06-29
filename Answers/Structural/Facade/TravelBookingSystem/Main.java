public class Main {
    public static void main(String[] args) {
        TravelBookingFacade travelFacade = new TravelBookingFacade();

        // Scenario 1: A clean, standard booking run
        TripRequest cleanRequest = new TripRequest("Aniket", "AI-101", "Marriott Deluxe", "UberSedan", 45000.00);
        travelFacade.bookTrip(cleanRequest);

        // Scenario 2: Triggering a simulated business failure during hotel booking execution
        TripRequest failingRequest = new TripRequest("Rahul", "Emirates-EK203", "FAIL_HOTEL", "LyftSUV", 89000.00);
        travelFacade.bookTrip(failingRequest);
    }
}