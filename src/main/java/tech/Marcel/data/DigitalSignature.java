
package tech.Marcel.data;

import java.util.Arrays;
import tech.Marcel.exceptions.DigitalSignatureException;
import tech.Marcel.exceptions.DigitalEmptySignatureException;

public final class DigitalSignature {

    private final byte[] signature;

    public DigitalSignature(byte[] signature)
            throws DigitalSignatureException {

        if (signature == null) {
            throw new DigitalSignatureException( "DigitalSignature cannot be null" );
        }

        if (signature.length == 0) {
            throw new DigitalEmptySignatureException("DigitalSignature cannot be empty" );
        }

        this.signature = signature.clone();
    }

    public byte[] getSignature() {
        return signature.clone();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        DigitalSignature that = (DigitalSignature) o;

        return Arrays.equals(signature, that.signature);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(signature);
    }

    @Override
    public String toString() {
        return "DigitalSignature{" +
                "signature=" + Arrays.toString(signature) +
                '}';
    }
}
