package tech.Marcel.exceptions;

public class ProductAlreadyInPrescriptionException extends Exception{
    public ProductAlreadyInPrescriptionException(String message){
        super(message);
    }
}
