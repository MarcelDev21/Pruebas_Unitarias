
package tech.Marcel.data;

import tech.Marcel.exceptions.ProductIDContainException;
import tech.Marcel.exceptions.ProductIDException;

public final class ProductID {

    private final String productID;

    public ProductID(String code) throws ProductIDException, ProductIDContainException {

        if (code == null) {
            throw new ProductIDException("ProductID cannot be null");
        }

        if (!code.matches("[0-9]{12}")) {
            throw new ProductIDContainException( "ProductID must contain exactly 12 numeric digits" );
        }

        this.productID = code;
    }

    public String getProductID() {
        return productID;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ProductID productID1 = (ProductID) o;

        return productID.equals(productID1.productID);
    }

    @Override
    public int hashCode() {
        return productID.hashCode();
    }

    @Override
    public String toString() {
        return "ProductID{" +
                "productID='" + productID + '\'' +
                '}';
    }
}
