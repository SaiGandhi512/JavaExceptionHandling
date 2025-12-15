class AirlineBookingException {

    public static void main(String[] args) {

        int availableSeats = 0;

        try {
            if (availableSeats <= 0) {
                throw new Exception("Booking Failed: No seats available on this flight");
            }

            System.out.println("Ticket booked successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
