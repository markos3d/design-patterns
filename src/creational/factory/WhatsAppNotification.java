package creational.factory;

class WhatsAppNotification implements Notification {

    @Override
    public void notifyUser() {
        System.out.println("Sending whatsapp ...");
    }
    
}
