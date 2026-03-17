package so.uredjaj;

import domain.AbstractDomainObject;
import domain.Uredjaj;
import java.sql.SQLException;
import java.util.ArrayList;
import so.AbstractSO;

public class SOSelectListaUredjajaPoKriterijumu extends AbstractSO {

    private ArrayList<Uredjaj> listaUredjaja;
    private String kriterijum;

    public SOSelectListaUredjajaPoKriterijumu(String kriterijum) throws Exception {
        this.kriterijum = kriterijum;
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Uredjaj)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Uredjaj!");
        }
        if (kriterijum == null || kriterijum.trim().isEmpty()) {
            throw new Exception("Kriterijum pretrage ne sme biti prazan!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        try {
            Uredjaj uredjaj = (Uredjaj) ado;
            uredjaj.setModel("%" + kriterijum + "%");
            
            listaUredjaja = (ArrayList<Uredjaj>) (ArrayList<?>) databaseBroker.select(uredjaj);
            if (listaUredjaja == null || listaUredjaja.isEmpty()) {
                throw new Exception("Sistem ne može da pronađe listu uređaja za dati kriterijum!");
            }
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da pronađe uređaje prema kriterijumu!");
        }
    }

    public ArrayList<Uredjaj> getListaUredjaja() {
        return listaUredjaja;
    }
}
