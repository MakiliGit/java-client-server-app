package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

public class Dogadjaj extends AbstractDomainObject {

    private int id;
    private String naziv;
    private Date datumOd;
    private Date datumDo;
    private Administrator administrator;

    @Override
    public String toString() {
        return naziv;
    }

    public Dogadjaj() {
    }

    public Dogadjaj(int id, String naziv, Date datumOd, Date datumDo, Administrator administrator) {
        this.id = id;
        this.naziv = naziv;
        this.datumOd = datumOd;
        this.datumDo = datumDo;
        this.administrator = administrator;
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

    public Date getDatumOd() {
        return datumOd;
    }

    public void setDatumOd(Date datumOd) {
        this.datumOd = datumOd;
    }

    public Date getDatumDo() {
        return datumDo;
    }

    public void setDatumDo(Date datumDo) {
        this.datumDo = datumDo;
    }

    public Administrator getAdministrator() {
        return administrator;
    }

    public void setAdministrator(Administrator administrator) {
        this.administrator = administrator;
    }

    @Override
    public String nazivTabele() {
        return "dogadjaj";
    }

    @Override
    public String alijas() {
        return "d";
    }

    @Override
    public String join() {
        return "LEFT JOIN administrator a ON (d.administratorId = a.id)";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            Administrator a = new Administrator(rs.getInt("a.id"), rs.getString("a.korisnickoIme"), rs.getString("a.lozinka"));

            Dogadjaj d = new Dogadjaj(
                    rs.getInt("d.id"),
                    rs.getString("d.naziv"),
                    rs.getDate("d.datumOd"),
                    rs.getDate("d.datumDo"),
                    a
            );
            lista.add(d);
        }

        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return "(naziv, datumOd, datumDo, administratorId)";
    }

    @Override
    public String vrednostZaPrimarniKljuc() {
        return "id = " + id;
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + naziv + "', '" + new java.sql.Date(datumOd.getTime()) + "', "
                + (datumDo != null ? "'" + new java.sql.Date(datumDo.getTime()) + "'" : "NULL") + ", "
                + (administrator != null ? administrator.getId() : "NULL");
    }

    @Override
    public String vrednostiZaUpdate() {
        return "naziv = '" + naziv + "', datumOd = '" + new java.sql.Date(datumOd.getTime()) + "', "
                + "datumDo = " + (datumDo != null ? "'" + new java.sql.Date(datumDo.getTime()) + "'" : "NULL") + ", "
                + "administratorId = " + (administrator != null ? administrator.getId() : "NULL");
    }

//    @Override
//    public String uslov() {
//        if (id != 0) {
//            return "WHERE d.id = " + id;
//        } else if (naziv != null && !naziv.trim().isEmpty()) {
//            return "WHERE d.naziv LIKE '%" + naziv.trim().replace("'", "''") + "%'";
//        }
//        return "";
//    }
//
//
//    @Override
//    public String uslov() {
//        if (id != 0) {
//            return "WHERE d.id = " + id;
//        }
//
//        if (naziv != null && !naziv.trim().isEmpty()) {
//            String kriterijum = naziv.trim();
//            try {
//                long adminId = Long.parseLong(kriterijum);
//
//                return "WHERE d.administratorId = " + adminId;
//            } catch (NumberFormatException e) {
//
//                return "WHERE d.naziv LIKE '%" + kriterijum.replace("'", "''") + "%'";
//            }
//        }
//
//        return "";
//    }
    @Override
    public String uslov() {
        if (id != 0) {
            return "WHERE d.id = " + id;
        }

        if (naziv != null && !naziv.trim().isEmpty()) {
            String kriterijum = naziv.trim();
            try {

                long adminId = Long.parseLong(kriterijum);
                return "WHERE d.administratorId = " + adminId;
            } catch (NumberFormatException e) {

                String tekstualniKriterijum = kriterijum.replace("'", "''");
                return "WHERE d.naziv LIKE '%" + tekstualniKriterijum + "%' OR a.korisnickoIme LIKE '%" + tekstualniKriterijum + "%'";
            }
        }

        return "";
    }
}
