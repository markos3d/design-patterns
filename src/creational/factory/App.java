package creational.factory;

class App {
    public static void main(String[] args) throws Exception {
        Notification smsNotification = NotificationFactory.createNotification("sms");
        smsNotification.notifyUser();

        Notification emailNotification = NotificationFactory.createNotification("email");
        emailNotification.notifyUser();

        Notification whatsappNotification = NotificationFactory.createNotification("whatsapp");
        whatsappNotification.notifyUser();
    }
}
