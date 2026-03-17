package so.uredjaj;

import domain.AbstractDomainObject;
import domain.Uredjaj;
import java.sql.SQLException;
import so.AbstractSO;

public class SODeleteUredjaj extends AbstractSO {

    public SODeleteUredjaj() throws Exception {
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Uredjaj)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Uredjaj!");
        }
        Uredjaj uredjaj = (Uredjaj) ado;
        if (uredjaj.getId() <= 0) {
            throw new Exception("ID uredjaja nije validan!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        try {
            databaseBroker.delete(ado);
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da obriše uređaj!");
        }
    }
}
