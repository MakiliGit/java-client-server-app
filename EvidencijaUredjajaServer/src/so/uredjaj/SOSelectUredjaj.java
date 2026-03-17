package so.uredjaj;

import domain.AbstractDomainObject;
import domain.Uredjaj;
import java.sql.SQLException;
import java.util.ArrayList;
import so.AbstractSO;

public class SOSelectUredjaj extends AbstractSO {

    private Uredjaj uredjaj;
    private int uredjajID;

    public SOSelectUredjaj(int uredjajID) throws Exception {
        this.uredjajID = uredjajID;
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Uredjaj)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Uredjaj!");
        }
        if (uredjajID <= 0) {
            throw new Exception("ID uredjaja nije validan!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        try {
            Uredjaj u = (Uredjaj) ado;
            u.setId(uredjajID);
            ArrayList<AbstractDomainObject> rezultat = databaseBroker.select(u);
            uredjaj = (Uredjaj) rezultat.get(0);
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da učita uređaj!");
        }
    }

    public Uredjaj getUredjaj() {
        return uredjaj;
    }
}
