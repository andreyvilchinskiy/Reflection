package kt1;
//вариант Notification в виде класса
public final class PushNotification implements Notification {
    private final String deviceToken;
    private final String title;

    public PushNotification(String deviceToken, String title) {
        this.deviceToken = deviceToken;
        this.title = title;
    }

    public String getDeviceToken() {
        return deviceToken;
    }

    public String getTitle() {
        return title;
    }
}