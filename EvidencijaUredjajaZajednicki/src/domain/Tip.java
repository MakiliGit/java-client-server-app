package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Objects;

public class Tip extends AbstractDomainObject {

    private int id;
    private String naziv;

    public Tip() {
    }

    public Tip(int id, String naziv) {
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
        return "tip";
    }

    @Override
    public String alijas() {
        return "t";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            Tip tip = new Tip(
                    rs.getInt("id"),
                    rs.getString("naziv")
            );
            lista.add(tip);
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
        final Tip other = (Tip) obj;
        return Objects.equals(this.naziv, other.naziv);
    }

}
