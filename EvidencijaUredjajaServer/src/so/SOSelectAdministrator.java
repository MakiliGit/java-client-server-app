package so;

import domain.AbstractDomainObject;
import domain.Administrator;
import java.util.ArrayList;

public class SOSelectAdministrator extends AbstractSO {

    private Administrator administrator;
    private String korisnickoIme;
    private String lozinka;

    public SOSelectAdministrator(String korisnickoIme, String lozinka) throws Exception {
        this.korisnickoIme = korisnickoIme;
        this.lozinka = lozinka;
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Administrator)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Administrator!");
        }
        if (korisnickoIme == null || korisnickoIme.isEmpty() || lozinka == null || lozinka.isEmpty()) {
            throw new Exception("Korisnicko ime i lozinka moraju biti popunjeni!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        Administrator adminZaPretragu = new Administrator(0, korisnickoIme, lozinka);
        ArrayList<AbstractDomainObject> rezultat = databaseBroker.select(adminZaPretragu);

        if (!rezultat.isEmpty()) {
            administrator = (Administrator) rezultat.get(0);
        } else {
            throw new Exception("Sistem ne može izvršiti prijavljivanje!");
        }
    }

    public Administrator getAdministrator() {
        return administrator;
    }
}
