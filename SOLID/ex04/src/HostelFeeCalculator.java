import java.util.*;

public class HostelFeeCalculator 
{
    private final BookingRepository repository;
    private int bookingSequence = 7780;           // naam badla

    public HostelFeeCalculator(BookingRepository repository) 
    {
        this.repository = repository;
    }

    // `process` ko `handle` karne ka naam diya, zyada clear
    public void handle(BookingRequest request) 
    {
        // monthly charge nikalte hain
        Money monthly = computeMonthlyCharge(request);
        
        Money deposit = new Money(5000.00);

        ReceiptPrinter.printReceipt(request, monthly, deposit);

        String bookingId = "H-" + (++bookingSequence);

        repository.saveBooking(bookingId, request, monthly, deposit);
    }

    private Money computeMonthlyCharge(BookingRequest request) 
    {
        RoomPricing pricing = RoomPricingFactory.pricingForRoom(request.roomKind);
        Money roomFee = pricing.monthlyFee();

        Money addOnFees = Money.ZERO;
        for (AddOn addOn : request.extras) 
        {
            AddOnPricing aPricing = AddOnPricingFactory.pricingFor(addOn);
            addOnFees = addOnFees.add(aPricing.monthlyFee());
        }

        return roomFee.add(addOnFees);
    }
}