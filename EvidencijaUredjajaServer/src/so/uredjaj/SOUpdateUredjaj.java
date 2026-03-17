/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.uredjaj;

import domain.AbstractDomainObject;
import domain.Uredjaj;
import java.sql.SQLException;
import so.AbstractSO;


public class SOUpdateUredjaj extends AbstractSO {

    public SOUpdateUredjaj() throws Exception {
    }

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Uredjaj)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Uredjaj!");
        }
        Uredjaj uredjaj = (Uredjaj) ado;
        if (uredjaj.getModel() == null || uredjaj.getModel().isEmpty()) {
            throw new Exception("Model uredjaja ne sme biti prazan!");
        }
        if (uredjaj.getProizvodjac() == null) {
            throw new Exception("Proizvodjac uredjaja mora biti postavljen!");
        }
        if (uredjaj.getTip() == null) {
            throw new Exception("Tip uredjaja mora biti postavljen!");
        }
        if (uredjaj.getId() == 0) {
            throw new Exception("ID uredjaja mora biti postavljen za ažuriranje!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        Uredjaj uredjaj = (Uredjaj) ado;
        try {
            databaseBroker.update(uredjaj);
        } catch (SQLException ex) {
            throw new Exception("Sistem ne može da izmeni uređaj!");
        }
    }
}
