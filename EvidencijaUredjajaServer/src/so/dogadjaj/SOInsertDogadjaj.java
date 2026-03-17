/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.dogadjaj;

import domain.AbstractDomainObject;
import domain.Dogadjaj;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import so.AbstractSO;


public class SOInsertDogadjaj extends AbstractSO {

    public SOInsertDogadjaj() throws Exception {
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Dogadjaj)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Dogadjaj!");
        }
        Dogadjaj dogadjaj = (Dogadjaj) ado;
        if (dogadjaj.getNaziv() == null || dogadjaj.getNaziv().isEmpty()) {
            throw new Exception("Naziv dogadjaja ne sme biti prazan!");
        }
        if (dogadjaj.getDatumOd() == null || dogadjaj.getDatumDo() == null) {
            throw new Exception("Datumi moraju biti postavljeni!");
        }
        System.out.println(new SimpleDateFormat("dd MM yyyy").format(dogadjaj.getDatumOd().getTime()));
        System.out.println(new SimpleDateFormat("dd MM yyyy").format(dogadjaj.getDatumDo().getTime()));
        if (dogadjaj.getDatumOd().after(dogadjaj.getDatumDo())) {
            throw new Exception("Datum pocetka mora biti pre datuma zavrsetka!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        Dogadjaj dogadjaj = (Dogadjaj) ado;
        try {
            databaseBroker.insert(dogadjaj);
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da zapamti događaj!");
        }
    }
}
