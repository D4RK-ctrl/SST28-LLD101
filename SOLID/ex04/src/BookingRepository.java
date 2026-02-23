public interface BookingRepository 
{
    // naam bhi thoda aur descriptive
    void saveBooking(String id, BookingRequest req, Money monthly, Money deposit);
}