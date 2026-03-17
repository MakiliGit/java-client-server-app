package so.zaduzenje;

import domain.AbstractDomainObject;
import domain.Zaduzenje;
import java.sql.SQLException;
import java.util.ArrayList;
import so.AbstractSO;

public class SOSelectListaZaduzenja extends AbstractSO {

    private ArrayList<Zaduzenje> listaZaduzenja;

    public SOSelectListaZaduzenja() throws Exception {
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Zaduzenje)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Zaduzenje!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        try {
            listaZaduzenja = (ArrayList<Zaduzenje>) (ArrayList<?>) databaseBroker.select(ado);
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da pronađe listu zaduženja!");
        }
    }

    public ArrayList<Zaduzenje> getListaZaduzenja() {
        return listaZaduzenja;
    }
}
