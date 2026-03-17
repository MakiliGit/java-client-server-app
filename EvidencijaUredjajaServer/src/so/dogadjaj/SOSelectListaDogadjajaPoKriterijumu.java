package so.dogadjaj;

import domain.AbstractDomainObject;
import domain.Dogadjaj;
import java.sql.SQLException;
import java.util.ArrayList;
import so.AbstractSO;

public class SOSelectListaDogadjajaPoKriterijumu extends AbstractSO {

    private ArrayList<Dogadjaj> listaDogadjaja;
    private String kriterijum;

    public SOSelectListaDogadjajaPoKriterijumu(String kriterijum) throws Exception {
        this.kriterijum = kriterijum;
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Dogadjaj)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Dogadjaj!");
        }
        if (kriterijum == null || kriterijum.trim().isEmpty()) {
            throw new Exception("Kriterijum pretrage ne sme biti prazan!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        try {
            Dogadjaj dogadjaj = (Dogadjaj) ado;
            dogadjaj.setNaziv(kriterijum);
            listaDogadjaja = (ArrayList<Dogadjaj>) (ArrayList<?>) databaseBroker.select(dogadjaj);
            if (listaDogadjaja == null || listaDogadjaja.isEmpty()) {
                throw new Exception("Sistem ne može da pronađe listu događaja za dati kriterijum!");
            }
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da pronađe događaje prema kriterijumu!");
        }
    }

    public ArrayList<Dogadjaj> getListaDogadjaja() {
        return listaDogadjaja;
    }
}
