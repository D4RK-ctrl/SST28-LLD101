public class FakeBookingRepo implements BookingRepository 
{
    @Override
    public void saveBooking(String id, BookingRequest req, Money monthly, Money deposit) 
    {
        // console pe simulate kar diya
        System.out.println("Saved booking: " + id);
    }
}