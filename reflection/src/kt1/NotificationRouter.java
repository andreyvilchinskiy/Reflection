package kt1;
// маршрут для отправки уведомления
public final class NotificationRouter {

    private NotificationRouter() {}

    public static String getRoutingKey(Notification notification) {
        return switch (notification) {
            case Notification.EmailNotification email -> "route.email." + email.email();
            case Notification.SmsNotification sms -> "route.sms." + sms.getPhone();
            case PushNotification push -> "route.push." + push.getDeviceToken();
        };
    }
}