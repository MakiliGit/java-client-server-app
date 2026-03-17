package so;

import domain.AbstractDomainObject;
import domain.Proizvodjac;
import java.sql.SQLException;
import java.util.ArrayList;

public class SOSelectListaProizvodjaca extends AbstractSO {

    private ArrayList<Proizvodjac> listaProizvodjaca;

    public SOSelectListaProizvodjaca() throws Exception {
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Proizvodjac)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Proizvodjac!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        try {
            listaProizvodjaca = (ArrayList<Proizvodjac>) (ArrayList<?>) databaseBroker.select(ado);
            if (listaProizvodjaca == null || listaProizvodjaca.isEmpty()) {
                throw new Exception("Sistem ne može da pronađe proizvođače po zadatoj vrednosti!");
            }
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da pronađe proizvođače po zadatoj vrednosti!");
        }
    }

    public ArrayList<Proizvodjac> getListaProizvodjaca() {
        return listaProizvodjaca;
    }
}
