package tech.Marcel.medicalconsultation;

import tech.Marcel.data.ProductID;
import tech.Marcel.exceptions.IncorrectParametersException;

public class PrescriptionLine {

    private final ProductID productID;
    private final TakingGuideline guideline;
    private final int quantity;

    public PrescriptionLine (ProductID prodID, TakingGuideline guideline, int quantity) throws IncorrectParametersException {
        if(prodID == null || guideline == null){
            throw new IncorrectParametersException("Product and taking guideline are required");
        }
        if(quantity <= 0){
            throw new IncorrectParametersException("La cantidad tiene que ser superior a 0");
        }
        this.productID=prodID;
        this.guideline= guideline;
        this.quantity=quantity;
    }

    public ProductID getProductID() {
        return productID;
    }

    public TakingGuideline getGuideline() {
        return guideline;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "PrescriptionLine{" + "productID=" + productID + ", guideline=" + guideline
                + ", quantity=" + quantity + '}';
    }
}
