import java.util.*;

public class BookingRequest {
    // pehle field `roomType` tha, ab `roomKind` – thoda readable
    public final int roomKind;
    // `addOns` ko `extras` bola ja raha hai
    public final List<AddOn> extras;

    public BookingRequest(int roomKind, List<AddOn> extras) {
        this.roomKind = roomKind;
        this.extras = extras;
    }
}