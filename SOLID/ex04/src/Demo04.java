import java.util.*;

public class Demo04 
{
    public static void main(String[] args) 
    {
        System.out.println("=== Hostel Fee Calculator ===");
        
        BookingRepository bookingRepo = new FakeBookingRepo();
        HostelFeeCalculator calc = new HostelFeeCalculator(bookingRepo);
        
        BookingRequest request = new BookingRequest(
            LegacyRoomTypes.DOUBLE, 
            List.of(AddOn.LAUNDRY, AddOn.MESS)
        );
        
        calc.handle(request);
    }
}