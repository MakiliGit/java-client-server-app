package so.uredjaj;

import domain.AbstractDomainObject;
import domain.Uredjaj;
import java.sql.SQLException;
import java.util.ArrayList;
import so.AbstractSO;

public class SOSelectListaUredjaja extends AbstractSO {

    private ArrayList<Uredjaj> listaUredjaja;

    public SOSelectListaUredjaja() throws Exception {
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Uredjaj)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Uredjaj!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        try {
            listaUredjaja = (ArrayList<Uredjaj>) (ArrayList<?>) databaseBroker.select(ado);
            if (listaUredjaja == null || listaUredjaja.isEmpty()) {
                throw new Exception("Sistem ne može da nađe uređaje po zadatoj vrednosti!");
            }
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da nađe uređaje po zadatoj vrednosti!");
        }
    }

    public ArrayList<Uredjaj> getListaUredjaja() {
        return listaUredjaja;
    }
}
