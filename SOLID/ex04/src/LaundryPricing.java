public class LaundryPricing implements AddOnPricing 
{
    @Override
    public Money monthlyFee() 
    {
        return new Money(500.0);
    }
}