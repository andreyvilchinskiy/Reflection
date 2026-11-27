package kt1;
// две реализации
public sealed interface Notification
        permits Notification.EmailNotification,
        Notification.SmsNotification,
        PushNotification {

    record EmailNotification(String email, String subject) implements Notification {
    }

    final class SmsNotification implements Notification {
        private final String phone;
        private final String text;

        public SmsNotification(String phone, String text) {
            this.phone = phone;
            this.text = text;
        }

        public String getPhone() {
            return phone;
        }

        public String getText() {
            return text;
        }
    }
}