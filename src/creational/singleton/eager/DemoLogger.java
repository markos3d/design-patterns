package creational.singleton.eager;

public class DemoLogger {
    
    // static variable to hold the single instance
    // 
    // create the single instance when class is loaded
    private static final DemoLogger instance = new DemoLogger();

    // private constructor to prevent external instantiation
    private DemoLogger() {}

    // public method to return this single instance
    public static DemoLogger getInstance() {
        return instance;
    }

    // simple log message to display message
    public void log(String message) {
        System.out.println("LOG: " + message);
    }

}
