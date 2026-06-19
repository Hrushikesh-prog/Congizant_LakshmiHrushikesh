public class  Logger {
    private static Logger logger;
    private static String message;
    private Logger(String message) {
        this.message = message;
        System.out.println("Logger Object Created with message :"+message);
    }
    public static Logger getLogger(String msg) {
        if(logger == null) {
            logger = new Logger(msg);
        }else{
            System.out.println("Logger already exists with message :"+message);
        }
        return logger;
    }
}