package so.dogadjaj;

import domain.AbstractDomainObject;
import domain.Dogadjaj;
import java.sql.SQLException;
import java.util.ArrayList;
import so.AbstractSO;

public class SOSelectListaDogadjaja extends AbstractSO {

    private ArrayList<Dogadjaj> listaDogadjaja;

    public SOSelectListaDogadjaja() throws Exception {
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Dogadjaj)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Dogadjaj!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        try {
            listaDogadjaja = (ArrayList<Dogadjaj>) (ArrayList<?>) databaseBroker.select(ado);
            if (listaDogadjaja == null || listaDogadjaja.isEmpty()) {
                throw new Exception("Sistem ne može da pronađe listu događaja!");
            }
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da pronađe listu događaja!");
        }
    }

    public ArrayList<Dogadjaj> getListaDogadjaja() {
        return listaDogadjaja;
    }
}
