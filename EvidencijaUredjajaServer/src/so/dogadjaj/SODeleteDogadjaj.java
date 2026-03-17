package so.dogadjaj;

import domain.AbstractDomainObject;
import domain.Dogadjaj;
import java.sql.SQLException;
import so.AbstractSO;

public class SODeleteDogadjaj extends AbstractSO {

    public SODeleteDogadjaj() throws Exception {
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Dogadjaj)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Dogadjaj!");
        }
        Dogadjaj dogadjaj = (Dogadjaj) ado;
        if (dogadjaj.getId() <= 0) {
            throw new Exception("ID dogadjaja nije validan!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        try {
            databaseBroker.delete(ado);
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da obriše događaj!");
        }
    }
}
