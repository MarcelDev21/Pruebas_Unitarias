package tech.Marcel.exceptions;

public class DigitalEmptySignatureException extends DigitalSignatureException{
    public DigitalEmptySignatureException(String message){
        super(message);
    }
}
