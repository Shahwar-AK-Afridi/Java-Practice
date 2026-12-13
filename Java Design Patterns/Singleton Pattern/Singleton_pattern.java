public class Main {

    public static void main(String[] args) {

        Logger l1 = Logger.getInstance();

        Logger l2 = Logger.getInstance();

        Logger l3 = Logger.getInstance();

        System.out.println(l1 == l2);
        System.out.println(l2 == l3);

        l1.log("Application Started");

        l2.log("Order Created");

        l1.log("Order Confirmed");
    }
}


class Logger {

    private static final Logger INSTANCE = new Logger();

    private int messageCount;

    private Logger() {
        this.messageCount = 0;
    }

    public static Logger getInstance() {
        return INSTANCE;
    }

    public void log(String message) {

        this.messageCount++;

        System.out.println(
            this.messageCount + ": " + message
        );
    }
    
    public int getMessageCount() {

    // Your code here
    
    }
}