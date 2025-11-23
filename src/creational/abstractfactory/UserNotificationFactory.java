package creational.abstractfactory;

import creational.abstractfactory.email.EmailNotification;
import creational.abstractfactory.email.UserEmailNotification;
import creational.abstractfactory.sms.SmsNotification;
import creational.abstractfactory.sms.UserSmsNotification;

public class UserNotificationFactory implements NotificationFactory  {

    @Override
    public EmailNotification createEmailNotification() {
        return new UserEmailNotification();
    }

    @Override
    public SmsNotification createSmsNotification() {
        return new UserSmsNotification();
    }
    
}
