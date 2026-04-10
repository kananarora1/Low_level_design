public class SmsSender extends NotificationSender {
    public SmsSender(AuditLog audit) { super(audit); }

    @Override
    public void send(Notification n) {
        String phone = (n != null && n.phone != null) ? n.phone : "";
        String body = (n != null && n.body != null) ? n.body : "";
        System.out.println("SMS -> to=" + phone + " body=" + body);
        audit.add("sms sent");
    }
}
