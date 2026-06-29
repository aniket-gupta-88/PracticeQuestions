public class TravelBookingFacade {
    private final FlightService flightService;
    private final HotelService hotelService;
    private final CabService cabService;
    private final PaymentService paymentService;
    private final NotificationService notificationService;

    public TravelBookingFacade() {
        this.flightService = new FlightService();
        this.hotelService = new HotelService();
        this.cabService = new CabService();
        this.paymentService = new PaymentService();
        this.notificationService = new NotificationService();
    }

    public void bookTrip(TripRequest request) {
        System.out.println("\n--- Initiating Orchestration for Customer: " + request.customerName() + " ---");

        String flightId = null;
        String hotelId = null;
        String cabId = null;
        boolean paymentProcessed = false;

        try {
            // Step 1: Process Flight Booking
            flightId = flightService.bookFlight(request.customerName(), request.flightInfo());

            // Step 2: Process Hotel Booking
            hotelId = hotelService.bookRoom(request.customerName(), request.hotelInfo());

            // Step 3: Process Cab Reservation
            cabId = cabService.bookCab(request.customerName(), request.cabInfo());

            // Step 4: Authorize and Collect Payment
            paymentProcessed = paymentService.processPayment(request.customerName(), request.totalCost());

            // Step 5: Send final confirmation alert
            notificationService.sendEmail(request.customerName(), "Trip Booked! Everything confirmed.");
            System.out.println("[Facade Success] Complete itinerary booked flawlessly.");

        } catch (Exception e) {
            System.err.println("[Facade Intercepted Failure] Reason: " + e.getMessage());
            // Trigger compensating transaction rollbacks
            executeRollbackPipeline(request.customerName(), flightId, hotelId, cabId, paymentProcessed, request.totalCost());
        }
    }

    private void executeRollbackPipeline(String user, String flightId, String hotelId, String cabId, boolean paid, double cost) {
        System.out.println("\n--- Initializing Automated Compensation Rollback Logic ---");

        // Rollback operations execute in the exact inverse order of original assembly
        if (paid) {
            paymentService.processRefund(user, cost);
        }
        if (cabId != null) {
            cabService.cancelCab(cabId);
        }
        if (hotelId != null) {
            hotelService.cancelRoom(hotelId);
        }
        if (flightId != null) {
            flightService.cancelFlight(flightId);
        }

        notificationService.sendEmail(user, "Booking Failure Alert: All incomplete holds have been refunded.");
        System.out.println("--- Rollback Pipeline Execution Finished Safely ---\n");
    }
}