public class Notification {
    public final String title;   // email ka subject / sms ka title – generic name
    public final String body;    // message body
    public final String email;   // recipient e-mail (agar email sender)
    public final String phone;   // recipient phone number (sms/wa)

    public Notification(String title, String body, String email, String phone) {
        this.title = title; this.body = body; this.email = email; this.phone = phone;
    }
}