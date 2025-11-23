package creational.factory;

class SmsNotification implements Notification {

    @Override
    public void notifyUser() {
        System.out.println("Sending Sms ...");
    }
    
}
