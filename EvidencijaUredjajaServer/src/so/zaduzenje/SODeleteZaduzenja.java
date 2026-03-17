package so.zaduzenje;

import domain.AbstractDomainObject;
import domain.Zaduzenje;
import java.sql.SQLException;
import java.util.ArrayList;
import so.AbstractSO;

public class SODeleteZaduzenja extends AbstractSO {

    private ArrayList<Zaduzenje> listaZaduzenja;

    public SODeleteZaduzenja(ArrayList<Zaduzenje> listaZaduzenja) throws Exception {
        this.listaZaduzenja = listaZaduzenja;
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (listaZaduzenja == null) {
            throw new Exception("Lista zaduženja ne sme biti null!");
        }
        if (listaZaduzenja.isEmpty()) {
            throw new Exception("Lista zaduženja ne sme biti prazna!");
        }
        for (Zaduzenje zaduzenje : listaZaduzenja) {
            if (!(zaduzenje instanceof Zaduzenje)) {
                throw new Exception("Svi elementi liste moraju biti instance klase Zaduzenje!");
            }
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        try {
            for (Zaduzenje zaduzenje : listaZaduzenja) {
                databaseBroker.delete(zaduzenje);
            }

        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da obriše zaduženja!");
        }
    }
}
