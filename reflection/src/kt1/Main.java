package kt1;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        PaymentTransaction tx = new PaymentTransaction(
                "TX-1", new BigDecimal("100.50"), PaymentStatus.SUCCESS, LocalDateTime.now());
        System.out.println(tx);

        Notification email = new Notification.EmailNotification("a@b.com", "Hi");
        Notification sms = new Notification.SmsNotification("+79990001122", "Code 1234");
        Notification push = new PushNotification("token-xyz", "Welcome");

        System.out.println(NotificationRouter.getRoutingKey(email));
        System.out.println(NotificationRouter.getRoutingKey(sms));
        System.out.println(NotificationRouter.getRoutingKey(push));

        new DataProcessor().process();
    }
}