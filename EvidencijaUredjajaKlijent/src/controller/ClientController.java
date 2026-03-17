package controller;

import communication.*;
import domain.*;
import form.LoginForm;
import java.awt.BorderLayout;
import java.awt.Image;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class ClientController {

    private static ClientController instance;
    private Socket socket;
    public static Administrator prijavljeniAdministrator;
    public static LoginForm lf;

    private ClientController() throws Exception {
        try {
            socket = new Socket("localhost", 9000);
        } catch (Exception e) {
            throw new Exception("Nemate konekciju sa serverom!");
        }
    }

    public static ClientController getInstance() throws Exception {
        if (instance == null) {
            instance = new ClientController();
        }
        return instance;
    }

    public void odjaviAdministratora() throws Exception {
        sendRequest(Operation.LOGOUT, prijavljeniAdministrator.getKorisnickoIme());
        prijavljeniAdministrator = null;
    }

    public Administrator selectAdministrator(Administrator administrator) throws Exception {
        return (Administrator) sendRequest(Operation.SO_SELECT_ADMINISTRATOR, administrator);
    }

    public ArrayList<Proizvodjac> selectListaProizvodjaca() throws Exception {
        return (ArrayList<Proizvodjac>) sendRequest(Operation.SO_SELECT_LISTA_PROIZVODJACA, null);
    }

    public ArrayList<Tip> selectListaTipova() throws Exception {
        return (ArrayList<Tip>) sendRequest(Operation.SO_SELECT_LISTA_TIPOVA, null);
    }

//    DOGADJAJ ---------------------------------------------------------------------------------
    public void deleteDogadjaj(Dogadjaj dogadjaj) throws Exception {
        sendRequest(Operation.SO_DELETE_DOGADJAJ, dogadjaj);
    }

    public void insertDogadjaj(Dogadjaj dogadjaj) throws Exception {
        sendRequest(Operation.SO_INSERT_DOGADJAJ, dogadjaj);
    }

    public Dogadjaj selectDogadjaj(Dogadjaj dogadjaj) throws Exception {
        return (Dogadjaj) sendRequest(Operation.SO_SELECT_DOGADJAJ, dogadjaj);
    }

    public ArrayList<Dogadjaj> selectListaDogadjaja() throws Exception {
        return (ArrayList<Dogadjaj>) sendRequest(Operation.SO_SELECT_LISTA_DOGADJAJA, null);
    }

    public ArrayList<Dogadjaj> selectListaDogadjajaPoKriterijumu(String kriterijum) throws Exception {
        return (ArrayList<Dogadjaj>) sendRequest(Operation.SO_SELECT_LISTA_DOGADJAJA_PO_KRITERIJUMU, kriterijum);
    }

    public void updateDogadjaj(Dogadjaj dogadjaj) throws Exception {
        sendRequest(Operation.SO_UPDATE_DOGADJAJ, dogadjaj);
    }

//    UREDJAJ ---------------------------------------------------------------------------------
    public void deleteUredjaj(Uredjaj uredjaj) throws Exception {
        sendRequest(Operation.SO_DELETE_UREDJAJ, uredjaj);
    }

    public void insertUredjaj(Uredjaj uredjaj) throws Exception {
        sendRequest(Operation.SO_INSERT_UREDJAJ, uredjaj);
    }

    public ArrayList<Uredjaj> selectListaUredjaja() throws Exception {
        return (ArrayList<Uredjaj>) sendRequest(Operation.SO_SELECT_LISTA_UREDJAJA, null);
    }

    public ArrayList<Uredjaj> selectListaUredjajaPoKriterijumu(String kriterijum) throws Exception {
        return (ArrayList<Uredjaj>) sendRequest(Operation.SO_SELECT_LISTA_UREDJAJA_PO_KRITERIJUMU, kriterijum);
    }

    public Uredjaj selectUredjaj(Uredjaj uredjaj) throws Exception {
        return (Uredjaj) sendRequest(Operation.SO_SELECT_UREDJAJ, uredjaj);
    }

    public void updateUredjaj(Uredjaj uredjaj) throws Exception {
        sendRequest(Operation.SO_UPDATE_UREDJAJ, uredjaj);
    }

//    Zaduzenje ---------------------------------------------------------------------------------
    public void deleteZaduzenja(ArrayList<Zaduzenje> zaduzenja) throws Exception {
        sendRequest(Operation.SO_DELETE_ZADUZENJA, zaduzenja);
    }

    public void insertZaduzenja(List<Zaduzenje> zaduzenja) throws Exception {
        sendRequest(Operation.SO_INSERT_ZADUZENJA, zaduzenja);
    }

    public ArrayList<Zaduzenje> selectListaZaduzenja() throws Exception {
        return (ArrayList<Zaduzenje>) sendRequest(Operation.SO_SELECT_LISTA_ZADUZENJA, null);
    }

    public void updateZaduzenja(ArrayList<Zaduzenje> zaduzenjaZaAzuriranje) throws Exception {
        sendRequest(Operation.SO_UPDATE_ZADUZENJA, zaduzenjaZaAzuriranje);
    }

//    Ostalo ---------------------------------------------------------------------------------
    public static void postaviSliku(javax.swing.JPanel panel, String putanjaSlike) {
        ImageIcon imageIcon = new ImageIcon(putanjaSlike);
        Image image = imageIcon.getImage();
        Image newimg = image.getScaledInstance(panel.getWidth(), panel.getHeight(), java.awt.Image.SCALE_SMOOTH);
        imageIcon = new ImageIcon(newimg);
        JLabel backgroundLabel = new JLabel(imageIcon);
        backgroundLabel.setBounds(0, 0, panel.getWidth(), panel.getHeight());
        panel.setLayout(new BorderLayout());
        panel.add(backgroundLabel);
    }

    private Object sendRequest(Operation operation, Object object) throws Exception {
        Request request = new Request(operation, object);
        new Sender(socket).send(request);
        Response response = (Response) new Receiver(socket).receive();

        if (response.getException() != null) {
            throw response.getException();
        }
        return response.getObject();
    }

    public static void odjaviAdmina() {
        try {
            ClientController.getInstance().odjaviAdministratora();
            JOptionPane.showMessageDialog(null, "Uspešno ste odjavljeni.");
            lf.setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }

}
