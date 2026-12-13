public class Main {

    public static void main(String[] args) {

        Logger l1 = Logger.getInstance();
        Logger l2 = Logger.getInstance();

        l1.log("Application Started");
        l2.log("Order Created");

        System.out.println(l1 == l2);
        System.out.println(l2.getMessageCount());
    }
}


class Logger {

    private static Logger INSTANCE;
   
    private int messageCount;

    private Logger() {
        this.messageCount = 0;
    }

    public static Logger getInstance() {

        if(Logger.INSTANCE == null){

            INSTANCE = new Logger();
        }
        
        return INSTANCE;
    }

    public void log(String message) {

        this.messageCount++;

        System.out.println(
            this.messageCount + ": " + message
        );
    }
    
    public int getMessageCount() {

        
        return this.messageCount;
    }
}
