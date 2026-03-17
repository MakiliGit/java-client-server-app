package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

public class Zaduzenje extends AbstractDomainObject {

    private int id;
    private Date datum;
    private Dogadjaj dogadjaj;
    private Uredjaj uredjaj;
    private Administrator administrator;

    public Zaduzenje() {
    }

    public Zaduzenje(int id, Date datum, Dogadjaj dogadjaj, Uredjaj uredjaj, Administrator administrator) {
        this.id = id;
        this.datum = datum;
        this.dogadjaj = dogadjaj;
        this.uredjaj = uredjaj;
        this.administrator = administrator;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDatum() {
        return datum;
    }

    public void setDatum(Date datum) {
        this.datum = datum;
    }

    public Dogadjaj getDogadjaj() {
        return dogadjaj;
    }

    public void setDogadjaj(Dogadjaj dogadjaj) {
        this.dogadjaj = dogadjaj;
    }

    public Uredjaj getUredjaj() {
        return uredjaj;
    }

    public void setUredjaj(Uredjaj uredjaj) {
        this.uredjaj = uredjaj;
    }

    public Administrator getAdministrator() {
        return administrator;
    }

    public void setAdministrator(Administrator administrator) {
        this.administrator = administrator;
    }

    @Override
    public String nazivTabele() {
        return "zaduzenje";
    }

    @Override
    public String alijas() {
        return "z";
    }

    @Override
    public String join() {
        return "JOIN dogadjaj d ON (z.dogadjajId = d.id) "
                + "JOIN uredjaj u ON (z.uredjajId = u.id) "
                + "JOIN proizvodjac p ON (u.proizvodjacId = p.id) "
                + "JOIN tip t ON (u.tipId = t.id) "
                + "LEFT JOIN administrator ad ON (d.administratorId = ad.id) "
                + "LEFT JOIN administrator au ON (u.administratorId = au.id) "
                + "LEFT JOIN administrator az ON (z.administratorId = az.id)";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            Administrator adminDogadjaj = new Administrator(rs.getInt("ad.id"), rs.getString("ad.korisnickoIme"), rs.getString("ad.lozinka"));
            Administrator adminUredjaj = new Administrator(rs.getInt("au.id"), rs.getString("au.korisnickoIme"), rs.getString("au.lozinka"));
            Administrator adminZaduzenje = new Administrator(rs.getInt("az.id"), rs.getString("az.korisnickoIme"), rs.getString("az.lozinka"));

            Dogadjaj d = new Dogadjaj(
                    rs.getInt("d.id"),
                    rs.getString("d.naziv"),
                    rs.getDate("d.datumOd"),
                    rs.getDate("d.datumDo"),
                    adminDogadjaj
            );

            Proizvodjac p = new Proizvodjac(rs.getInt("p.id"), rs.getString("p.naziv"));
            Tip t = new Tip(rs.getInt("t.id"), rs.getString("t.naziv"));

            Uredjaj u = new Uredjaj(
                    rs.getInt("u.id"),
                    rs.getString("u.model"),
                    p,
                    t,
                    adminUredjaj
            );

            Zaduzenje z = new Zaduzenje(rs.getInt("z.id"), rs.getDate("z.datum"), d, u, adminZaduzenje);
            lista.add(z);
        }

        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return "(datum, dogadjajId, uredjajId, administratorId)";
    }

    @Override
    public String vrednostZaPrimarniKljuc() {
        return "id = " + id;
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + new java.sql.Date(datum.getTime()) + "', " + dogadjaj.getId() + ", " + uredjaj.getId() + ", " + (administrator != null ? administrator.getId() : "NULL");
    }

    @Override
    public String vrednostiZaUpdate() {
        return "datum = '" + new java.sql.Date(datum.getTime()) + "', dogadjajId = " + dogadjaj.getId()
                + ", uredjajId = " + uredjaj.getId()
                + ", administratorId = " + (administrator != null ? administrator.getId() : "NULL");
    }

    @Override
    public String uslov() {

        if (id != 0) {
            return "WHERE z.id = " + id;
        } else if (datum != null) {
            return "WHERE z.datum = '" + new java.sql.Date(datum.getTime()) + "'";
        } else if (uredjaj != null && uredjaj.getModel() != null && !uredjaj.getModel().trim().isEmpty()) {
            return "WHERE u.model LIKE '%" + uredjaj.getModel().trim().replace("'", "''") + "%'";
        }
        return "";
    }

//    @Override
//    public String uslov() {
//        if (id != 0) {
//            return "WHERE z.id = " + id;
//        } else if (dogadjaj != null && dogadjaj.getId() != 0 && uredjaj != null && uredjaj.getId() != 0) {
//            return "WHERE z.dogadjajId = " + dogadjaj.getId() + " AND z.uredjajId = " + uredjaj.getId();
//        } else if (dogadjaj != null && dogadjaj.getId() != 0) {
//            return "WHERE z.dogadjajId = " + dogadjaj.getId();
//        } else if (uredjaj != null && uredjaj.getModel() != null && !uredjaj.getModel().trim().isEmpty()) {
//            return "WHERE u.model LIKE '%" + uredjaj.getModel().trim().replace("'", "''") + "%'";
//        } else if (datum != null) {
//            return "WHERE z.datum = '" + new java.sql.Date(datum.getTime()) + "'";
//        }
//
//        return "";
//    }
//
//    @Override
//    public String uslov() {
//        if (id != 0) {
//            return "WHERE z.id = " + id;
//        }
//        else if (dogadjaj != null && dogadjaj.getId() != 0 && uredjaj != null && uredjaj.getId() != 0) {
//            return "WHERE z.dogadjajId = " + dogadjaj.getId() + " AND z.uredjajId = " + uredjaj.getId();
//        }
//        else if (dogadjaj != null && dogadjaj.getId() != 0) {
//            return "WHERE z.dogadjajId = " + dogadjaj.getId();
//        }
//        else if (uredjaj != null && uredjaj.getModel() != null && !uredjaj.getModel().trim().isEmpty()) {
//            return "WHERE u.model LIKE '%" + uredjaj.getModel().trim().replace("'", "''") + "%'";
//        }
//        else if (datum != null) {
//            return "WHERE z.datum = '" + new java.sql.Date(datum.getTime()) + "'";
//        }
//
//        return "";
//    }
}
