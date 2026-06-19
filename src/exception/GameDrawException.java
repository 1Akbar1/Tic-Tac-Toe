package exception;

public class GameDrawException extends RuntimeException{
    public GameDrawException(String message){
        super(message);
    }

    public GameDrawException(String message, Throwable cause) {
        super(message, cause);
    }

    public GameDrawException(Throwable cause) {
        super(cause);
    }

    protected GameDrawException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
