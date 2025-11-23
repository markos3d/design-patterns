package creational.abstractfactory;

import creational.abstractfactory.email.EmailNotification;
import creational.abstractfactory.sms.SmsNotification;

public interface NotificationFactory {
    EmailNotification createEmailNotification();
    SmsNotification createSmsNotification();
}
