public class DeluxeRoomPricing implements RoomPricing 
{
    @Override
    public Money monthlyFee() 
    {
        return new Money(16000.0);
    }

    @Override
    public String roomName() {
        return "DELUXE";
    }
}