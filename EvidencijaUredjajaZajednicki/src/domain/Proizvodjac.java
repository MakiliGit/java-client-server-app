package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Objects;

public class Proizvodjac extends AbstractDomainObject {

    private int id;
    private String naziv;

    public Proizvodjac() {
    }

    public Proizvodjac(int id, String naziv) {
        this.id = id;
        this.naziv = naziv;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    @Override
    public String nazivTabele() {
        return "proizvodjac";
    }

    @Override
    public String alijas() {
        return "p";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            Proizvodjac proizvodjac = new Proizvodjac(
                    rs.getInt("id"),
                    rs.getString("naziv")
            );
            lista.add(proizvodjac);
        }

        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return "(naziv)";
    }

    @Override
    public String vrednostZaPrimarniKljuc() {
        return "id = " + id;
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + naziv + "'";
    }

    @Override
    public String vrednostiZaUpdate() {
        return "naziv = '" + naziv + "'";
    }

    @Override
    public String toString() {
        return naziv;
    }

    @Override
    public String uslov() {
        if (naziv != null && !naziv.trim().isEmpty()) {
            return "WHERE Naziv LIKE '%" + naziv.trim().replace("'", "''") + "%'";
        }
        return "";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Proizvodjac other = (Proizvodjac) obj;
        return Objects.equals(this.naziv, other.naziv);
    }

}
