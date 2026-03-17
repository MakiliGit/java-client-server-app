/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.dogadjaj;

import domain.AbstractDomainObject;
import domain.Dogadjaj;
import java.sql.SQLException;
import so.AbstractSO;


public class SOUpdateDogadjaj extends AbstractSO {

    public SOUpdateDogadjaj() throws Exception {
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
        if (dogadjaj.getDatumOd().after(dogadjaj.getDatumDo())) {
            throw new Exception("Datum pocetka mora biti pre datuma zavrsetka!");
        }
        if (dogadjaj.getId() == 0) {
            throw new Exception("ID dogadjaja mora biti postavljen za ažuriranje!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        try {
            databaseBroker.update(ado);
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da izmeni događaj!");
        }
    }
}
