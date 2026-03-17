package so;

import domain.AbstractDomainObject;
import domain.Tip;
import java.sql.SQLException;
import java.util.ArrayList;

public class SOSelectListaTipova extends AbstractSO {

    private ArrayList<Tip> listaTipova;

    public SOSelectListaTipova() throws Exception {
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Tip)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Tip!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        try {
            listaTipova = (ArrayList<Tip>) (ArrayList<?>) databaseBroker.select(ado);
            if (listaTipova == null || listaTipova.isEmpty()) {
                throw new Exception("Sistem ne može da pronađe tipove po zadatoj vrednosti!");
            }
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da pronađe tipove po zadatoj vrednosti!");
        }
    }

    public ArrayList<Tip> getListaTipova() {
        return listaTipova;
    }
}
