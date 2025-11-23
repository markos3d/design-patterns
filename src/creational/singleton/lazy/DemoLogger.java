package creational.singleton.lazy;

public class DemoLogger {
    
    // static variable to hold the single instance
    private static DemoLogger instance;

    // private constructor to prevent external instantiation
    private DemoLogger() {}

    // public method to return this single instance (with lazy initialization)
    public static DemoLogger getInstance() {

        // create instance if it doesn't exist
        if(instance == null) {
            instance = new DemoLogger();
        }
        return instance;
    }

    // simple log message to display message
    public void log(String message) {
        System.out.println("LOG: " + message);
    }

}
