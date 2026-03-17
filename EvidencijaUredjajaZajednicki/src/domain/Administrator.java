package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Administrator extends AbstractDomainObject {

    private int id;
    private String korisnickoIme;
    private String lozinka;

    public Administrator() {
    }

    public Administrator(int id, String korisnickoIme, String lozinka) {
        this.id = id;
        this.korisnickoIme = korisnickoIme;
        this.lozinka = lozinka;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    public String getLozinka() {
        return lozinka;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

    @Override
    public String nazivTabele() {
        return "administrator";
    }

    @Override
    public String alijas() {
        return "a";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            Administrator admin = new Administrator(
                    rs.getInt("id"),
                    rs.getString("korisnickoIme"),
                    rs.getString("lozinka")
            );
            lista.add(admin);
        }

        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return "(korisnickoIme, lozinka)";
    }

    @Override
    public String vrednostZaPrimarniKljuc() {
        return "id = " + id;
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + korisnickoIme + "', '" + lozinka + "'";
    }

    @Override
    public String vrednostiZaUpdate() {
        return "korisnickoIme = '" + korisnickoIme + "', lozinka = '" + lozinka + "'";
    }

    @Override
    public String toString() {
        return korisnickoIme;
    }

    @Override
    public String uslov() {
        if (korisnickoIme != null && !korisnickoIme.isEmpty() && lozinka != null && !lozinka.isEmpty()) {
            return "WHERE KorisnickoIme = '" + korisnickoIme + "' AND Lozinka = '" + lozinka + "' ";
        }
        return "";
    }
}
