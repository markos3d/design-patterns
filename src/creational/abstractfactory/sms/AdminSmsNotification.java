package creational.abstractfactory.sms;

public class AdminSmsNotification implements SmsNotification {

    @Override
    public void notifyUser() {
        System.out.println("Sending admin sms notification");
    }
    
}
