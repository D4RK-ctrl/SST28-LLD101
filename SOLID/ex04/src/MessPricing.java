public class MessPricing implements AddOnPricing 
{
    @Override
    public Money monthlyFee() 
    {
        return new Money(1000.0);
    }
}