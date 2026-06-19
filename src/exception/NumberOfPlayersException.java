package exception;

public class NumberOfPlayersException extends RuntimeException{
    public NumberOfPlayersException() {
        super();
    }

    public NumberOfPlayersException(String message) {
        super(message);
    }

    public NumberOfPlayersException(String message, Throwable cause) {
        super(message, cause);
    }

    public NumberOfPlayersException(Throwable cause) {
        super(cause);
    }

    protected NumberOfPlayersException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
