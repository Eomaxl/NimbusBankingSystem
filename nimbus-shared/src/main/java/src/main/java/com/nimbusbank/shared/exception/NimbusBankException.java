package src.main.java.com.nimbusbank.shared.exception;

public class NimbusBankException extends RuntimeException {
    private final String errorCode;

    public NimbusBankException(String message){
        super(message);
        this.errorCode =  "NIMBUS_ERROR";
    }

    public NimbusBankException(String message, String errorCode){
        super(message);
        this.errorCode = errorCode;
    }

    public NimbusBankException(String message, Throwable cause) {
        super(message,cause);
        this.errorCode = "NIMBUS_ERROR";
    }

    public NimbusBankException(String message, String errorCode, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public String getErrorCode(){
        return errorCode;
    }
}