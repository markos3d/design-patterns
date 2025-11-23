package creational.singleton.billpugh;

public class DemoLogger {

    // private constructor to prevent external instantiation
    private DemoLogger() {}


    // Static inner class holds the single instance
    // This inner class is not loaded until getInstance() is called (lazy init)
    // This provides lazy initialization and is threadsafe without synchronized keyword
    private static class SingletonHelper {
        private static final DemoLogger INSTANCE = new DemoLogger();
    }

    // public method to return this single instance
    public static DemoLogger getInstance() {
        return SingletonHelper.INSTANCE;
    }

    // simple log message to display message
    public void log(String message) {
        System.out.println("LOG: " + message);
    }

}
