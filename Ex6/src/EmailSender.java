public class EmailSender extends NotificationSender {
    public EmailSender(AuditLog audit) { super(audit); }

    @Override
    public void send(Notification n) {
        String body = (n != null && n.body != null) ? n.body : "";
        String subject = (n != null && n.subject != null) ? n.subject : "";
        String email = (n != null && n.email != null) ? n.email : "";
        System.out.println("EMAIL -> to=" + email + " subject=" + subject + " body=" + body);
        audit.add("email sent");
    }
}
