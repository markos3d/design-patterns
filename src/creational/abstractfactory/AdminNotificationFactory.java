package creational.abstractfactory;

import creational.abstractfactory.email.AdminEmailNotification;
import creational.abstractfactory.email.EmailNotification;
import creational.abstractfactory.sms.AdminSmsNotification;
import creational.abstractfactory.sms.SmsNotification;

public class AdminNotificationFactory implements NotificationFactory {

    @Override
    public EmailNotification createEmailNotification() {
        return new AdminEmailNotification();
    }

    @Override
    public SmsNotification createSmsNotification() {
        return new AdminSmsNotification();
    }
    
}
