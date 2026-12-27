package tech.Marcel.data;

import tech.Marcel.exceptions.AlphaNumerucExceptions;
import tech.Marcel.exceptions.CipWithCaratereExceptions;
import tech.Marcel.exceptions.HealthCardIDException;

final public class HealthCardID {

    private final String personalID;

    public HealthCardID(String code) throws HealthCardIDException, CipWithCaratereExceptions, AlphaNumerucExceptions {
        if(code == null){
            throw new HealthCardIDException("tu cip no puede ser nullo");
        }
        if(code.length() != 16){
            throw new CipWithCaratereExceptions("no tiene el nombre de caracter exactos");
        }

        if (!code.matches("[a-zA-Z0-9]+")) {
            throw new AlphaNumerucExceptions("HealthCardID must be alphanumeric");
        }
        this.personalID = code;
    }

    public String getPersonalID() {
        return personalID;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        HealthCardID hcardID = (HealthCardID) o;
        return personalID.equals(hcardID.personalID);
    }

    @Override
    public int hashCode() { return personalID.hashCode(); }

    @Override
    public String toString() {
        return "HealthCardID{" + "personal code='" + personalID + '\'' + '}';
    }
}
