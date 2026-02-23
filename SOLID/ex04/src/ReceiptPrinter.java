import java.util.*;

public class ReceiptPrinter {
    // printing ka kaam – Calculator se alag karke SRP follow
    public static void printReceipt(BookingRequest req, Money monthly, Money deposit) {
        System.out.println("Room: " + LegacyRoomTypes.nameOf(req.roomKind) + " | AddOns: " + req.extras);
        System.out.println("Monthly: " + monthly);
        System.out.println("Deposit: " + deposit);
        System.out.println("TOTAL DUE NOW: " + monthly.add(deposit));
    }
}