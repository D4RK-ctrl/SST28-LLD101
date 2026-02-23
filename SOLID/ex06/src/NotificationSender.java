public abstract class NotificationSender {
    protected final AuditLog audit;

    protected NotificationSender(AuditLog audit) {
        this.audit = audit;
    }

    /**
     * template method – subclasses must validate and then send.
     * callers always invoke this single, stable entry point.
     */
    public final void send(Notification n) {
        validate(n);
        doSend(n);
    }

    // hook for subtype‑specific precondition checking
    protected abstract void validate(Notification n);

    // hook for subtype‑specific transport logic
    protected abstract void doSend(Notification n);
}