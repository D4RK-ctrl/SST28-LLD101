public class GymPricing implements AddOnPricing 
{
    @Override
    public Money monthlyFee() 
    {
        return new Money(300.0);
    }
}