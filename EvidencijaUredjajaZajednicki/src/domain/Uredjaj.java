package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Uredjaj extends AbstractDomainObject {

    private int id;
    private String model;
    private Proizvodjac proizvodjac;
    private Tip tip;
    private Administrator administrator;

    public Uredjaj() {
    }

    public Uredjaj(int id, String model, Proizvodjac proizvodjac, Tip tip, Administrator administrator) {
        this.id = id;
        this.model = model;
        this.proizvodjac = proizvodjac;
        this.tip = tip;
        this.administrator = administrator;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Proizvodjac getProizvodjac() {
        return proizvodjac;
    }

    public void setProizvodjac(Proizvodjac proizvodjac) {
        this.proizvodjac = proizvodjac;
    }

    public Tip getTip() {
        return tip;
    }

    public void setTip(Tip tip) {
        this.tip = tip;
    }

    public Administrator getAdministrator() {
        return administrator;
    }

    public void setAdministrator(Administrator administrator) {
        this.administrator = administrator;
    }

    @Override
    public String nazivTabele() {
        return "uredjaj";
    }

    @Override
    public String alijas() {
        return "u";
    }

    @Override
    public String join() {
        return "JOIN proizvodjac p ON (u.proizvodjacId = p.id) "
                + "JOIN tip t ON (u.tipId = t.id) "
                + "LEFT JOIN administrator a ON (u.administratorId = a.id)";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            Proizvodjac p = new Proizvodjac(rs.getInt("p.id"), rs.getString("p.naziv"));
            Tip t = new Tip(rs.getInt("t.id"), rs.getString("t.naziv"));
            Administrator a = new Administrator(rs.getInt("a.id"), rs.getString("a.korisnickoIme"), rs.getString("a.lozinka"));

            Uredjaj u = new Uredjaj(
                    rs.getInt("u.id"),
                    rs.getString("u.model"),
                    p,
                    t,
                    a
            );
            lista.add(u);
        }

        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return "(model, proizvodjacId, tipId, administratorId)";
    }

    @Override
    public String vrednostZaPrimarniKljuc() {
        return "id = " + id;
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + model + "', " + proizvodjac.getId() + ", " + tip.getId() + ", "
                + (administrator != null ? administrator.getId() : "NULL");
    }

    @Override
    public String vrednostiZaUpdate() {
        return "model = '" + model + "', proizvodjacId = " + proizvodjac.getId()
                + ", tipId = " + tip.getId() + ", administratorId = "
                + (administrator != null ? administrator.getId() : "NULL");
    }

    @Override
    public String uslov() {
        if (id != 0) {
            return "WHERE u.id = " + id;
        } else if (model != null && !model.trim().isEmpty()) {
            return "WHERE u.model LIKE '%" + model.trim().replace("'", "''") + "%'";
        }
        return "";
    }
}
