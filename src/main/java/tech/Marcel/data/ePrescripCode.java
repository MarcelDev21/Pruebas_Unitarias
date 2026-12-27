
package tech.Marcel.data;


import tech.Marcel.exceptions.EPrescripCodeException;
import tech.Marcel.exceptions.EPrescripCodeFormatException;

public final class ePrescripCode {

    private final String code;

    public ePrescripCode(String code) throws EPrescripCodeException {

        if (code == null) {
            throw new EPrescripCodeException(
                    "ePrescripCode cannot be null"
            );
        }

        if (!code.matches("[A-Z0-9]{10}")) {
            throw new EPrescripCodeFormatException(
                    "ePrescripCode must contain exactly 10 uppercase alphanumeric characters"
            );
        }

        this.code = code;
    }

    public String getCode() {
        return code;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ePrescripCode that = (ePrescripCode) o;

        return code.equals(that.code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }

    @Override
    public String toString() {
        return "ePrescripCode{" +
                "code='" + code + '\'' +
                '}';
    }
}
