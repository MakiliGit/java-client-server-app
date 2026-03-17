package controller;

import domain.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import so.*;
import so.dogadjaj.SODeleteDogadjaj;
import so.dogadjaj.SOInsertDogadjaj;
import so.dogadjaj.SOSelectDogadjaj;
import so.dogadjaj.SOSelectListaDogadjaja;
import so.dogadjaj.SOSelectListaDogadjajaPoKriterijumu;
import so.dogadjaj.SOUpdateDogadjaj;
import so.uredjaj.SODeleteUredjaj;
import so.uredjaj.SOInsertUredjaj;
import so.uredjaj.SOSelectListaUredjaja;
import so.uredjaj.SOSelectListaUredjajaPoKriterijumu;
import so.uredjaj.SOSelectUredjaj;
import so.uredjaj.SOUpdateUredjaj;
import so.zaduzenje.SODeleteZaduzenja;
import so.zaduzenje.SOInsertZaduzenja;
import so.zaduzenje.SOSelectListaZaduzenja;
import so.zaduzenje.SOUpdateZaduzenja;

public class ServerController {

    private static ServerController controller;
    public static HashMap<Administrator, Socket> mapaUlogovanihAdministratora = new HashMap<>();

    //    OPSTE ---------------------------------------------------------------------------------
    public static boolean ukloniAdministratoraIzMape(String korisnickoIme) {
        boolean uklonjen = false;
        for (Map.Entry<Administrator, Socket> entry : mapaUlogovanihAdministratora.entrySet()) {
            Administrator a = entry.getKey();
            Socket s = entry.getValue();
            if (korisnickoIme.equals(a.getKorisnickoIme())) {
                mapaUlogovanihAdministratora.remove(a);
                uklonjen = true;
            }
        }
        return uklonjen;
    }

    public static Administrator SOSelectAdministrator(Administrator primljenAdministrator) throws Exception {
        for (Map.Entry<Administrator, Socket> entry : mapaUlogovanihAdministratora.entrySet()) {
            Administrator a = entry.getKey();
            Socket s = entry.getValue();

            if (primljenAdministrator.getKorisnickoIme().equals(a.getKorisnickoIme())) {
                Exception e = new Exception("Vec ste prijavljeni!");
                System.out.println(e.getMessage());
                throw e;
            }
        }

        SOSelectAdministrator so = new SOSelectAdministrator(primljenAdministrator.getKorisnickoIme(), primljenAdministrator.getLozinka());
        so.executeOperation(primljenAdministrator);
        return so.getAdministrator();
    }

    public static ArrayList<Proizvodjac> SOSelectListaProizvodjaca() throws Exception {
        SOSelectListaProizvodjaca so = new SOSelectListaProizvodjaca();
        so.executeOperation(new Proizvodjac());
        return so.getListaProizvodjaca();
    }

    public static ArrayList<Tip> SOSelectListaTipova() throws Exception {
        SOSelectListaTipova so = new SOSelectListaTipova();
        so.executeOperation(new Tip());
        return so.getListaTipova();
    }

//    DOGADJAJ ---------------------------------------------------------------------------------
    public static boolean SODeleteDogadjaj(Dogadjaj dogadjaj) throws Exception {
        SODeleteDogadjaj so = new SODeleteDogadjaj();
        so.executeOperation(dogadjaj);
        return true;
    }

    public static boolean SOInsertDogadjaj(Dogadjaj dogadjaj) throws Exception {
        SOInsertDogadjaj so = new SOInsertDogadjaj();
        so.executeOperation(dogadjaj);
        return true;
    }

    public static Dogadjaj SOSelectDogadjaj(Dogadjaj dogadjaj) throws Exception {
        SOSelectDogadjaj so = new SOSelectDogadjaj(dogadjaj.getId());
        so.executeOperation(dogadjaj);
        return so.getDogadjaj();
    }

    public static ArrayList<Dogadjaj> SOSelectListaDogadjaja() throws Exception {
        SOSelectListaDogadjaja so = new SOSelectListaDogadjaja();
        so.executeOperation(new Dogadjaj());
        return so.getListaDogadjaja();
    }

    public static ArrayList<Dogadjaj> SOSelectListaDogadjajaPoKriterijumu(String kriterijum) throws Exception {
        Dogadjaj dogadjaj = new Dogadjaj();
        dogadjaj.setNaziv("%" + kriterijum + "%");
        // dogadjaj.setId( kriterijum);

        SOSelectListaDogadjajaPoKriterijumu so = new SOSelectListaDogadjajaPoKriterijumu(kriterijum);
        so.executeOperation(dogadjaj);
        return so.getListaDogadjaja();
    }

    public static boolean SOUpdateDogadjaj(Dogadjaj dogadjaj) throws Exception {
        SOUpdateDogadjaj so = new SOUpdateDogadjaj();
        so.executeOperation(dogadjaj);
        return true;
    }

//    UREDJAJ ----------------------------------------------------------------------
    public static boolean SODeleteUredjaj(Uredjaj uredjaj) throws Exception {
        SODeleteUredjaj so = new SODeleteUredjaj();
        so.executeOperation(uredjaj);
        return true;
    }

    public static boolean SOInsertUredjaj(Uredjaj uredjaj) throws Exception {
        SOInsertUredjaj so = new SOInsertUredjaj();
        so.executeOperation(uredjaj);
        return true;
    }

    public static ArrayList<Uredjaj> SOSelectListaUredjaja() throws Exception {
        SOSelectListaUredjaja so = new SOSelectListaUredjaja();
        so.executeOperation(new Uredjaj());
        return so.getListaUredjaja();
    }

    public static ArrayList<Uredjaj> SOSelectListaUredjajaPoKriterijumu(String kriterijum) throws Exception {
        Uredjaj uredjaj = new Uredjaj();
        uredjaj.setModel("%" + kriterijum + "%");

        SOSelectListaUredjajaPoKriterijumu so = new SOSelectListaUredjajaPoKriterijumu(kriterijum);
        so.executeOperation(uredjaj);
        return so.getListaUredjaja();
    }

    public static Uredjaj SOSelectUredjaj(Uredjaj uredjaj) throws Exception {
        SOSelectUredjaj so = new SOSelectUredjaj(uredjaj.getId());
        so.executeOperation(uredjaj);
        return so.getUredjaj();
    }

    public static boolean SOUpdateUredjaj(Uredjaj uredjaj) throws Exception {
        SOUpdateUredjaj so = new SOUpdateUredjaj();
        so.executeOperation(uredjaj);
        return true;
    }

//    ZADUZENJE -----------------------------------------------------------------------
    public static void SODeleteZaduzenja(ArrayList<Zaduzenje> listaZaduzenje) throws Exception {
        SODeleteZaduzenja so = new SODeleteZaduzenja(listaZaduzenje);
        so.executeOperation(new Zaduzenje());
    }

    public static void SOInsertZaduzenja(ArrayList<Zaduzenje> listaZaduzenja) throws Exception {
        SOInsertZaduzenja so = new SOInsertZaduzenja(listaZaduzenja);
        so.executeOperation(new Zaduzenje());
    }

    public static ArrayList<Zaduzenje> SOSelectListaZaduzenja() throws Exception {
        SOSelectListaZaduzenja so = new SOSelectListaZaduzenja();
        so.executeOperation(new Zaduzenje());
        return so.getListaZaduzenja();
    }

    public static void SOUpdateZaduzenja(ArrayList<Zaduzenje> listaZaduzenja) throws Exception {
        SOUpdateZaduzenja so = new SOUpdateZaduzenja(listaZaduzenja);
        so.executeOperation(new Zaduzenje());
    }

}
