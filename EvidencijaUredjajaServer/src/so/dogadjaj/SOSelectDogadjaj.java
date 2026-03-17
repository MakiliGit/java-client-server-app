package so.dogadjaj;

import domain.AbstractDomainObject;
import domain.Dogadjaj;
import java.sql.SQLException;
import java.util.ArrayList;
import so.AbstractSO;

public class SOSelectDogadjaj extends AbstractSO {

    private Dogadjaj dogadjaj;
    private int dogadjajID;

    public SOSelectDogadjaj(int dogadjajID) throws Exception {
        this.dogadjajID = dogadjajID;
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Dogadjaj)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Dogadjaj!");
        }
        if (dogadjajID <= 0) {
            throw new Exception("ID dogadjaja nije validan!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        try {
            Dogadjaj d = (Dogadjaj) ado;
            d.setId(dogadjajID);
            ArrayList<AbstractDomainObject> rezultat = databaseBroker.select(d);
            dogadjaj = (Dogadjaj) rezultat.get(0);
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da učita događaj!");
        }
    }

    public Dogadjaj getDogadjaj() {
        return dogadjaj;
    }
}
