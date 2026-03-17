package thread;

import communication.*;
import static communication.Operation.SO_DELETE_DOGADJAJ;
import static communication.Operation.SO_DELETE_UREDJAJ;
import static communication.Operation.SO_INSERT_DOGADJAJ;
import static communication.Operation.SO_INSERT_UREDJAJ;
import static communication.Operation.SO_SELECT_DOGADJAJ;
import static communication.Operation.SO_SELECT_LISTA_DOGADJAJA;
import static communication.Operation.SO_SELECT_LISTA_DOGADJAJA_PO_KRITERIJUMU;
import static communication.Operation.SO_SELECT_LISTA_PROIZVODJACA;
import static communication.Operation.SO_SELECT_LISTA_TIPOVA;
import static communication.Operation.SO_SELECT_LISTA_UREDJAJA_PO_KRITERIJUMU;
import static communication.Operation.SO_SELECT_LISTA_ZADUZENJA;
import static communication.Operation.SO_UPDATE_DOGADJAJ;
import static communication.Operation.SO_UPDATE_UREDJAJ;
import controller.ServerController;
import static controller.ServerController.*;
import domain.*;
import java.net.Socket;
import java.util.ArrayList;

public class ClientThread extends Thread {

    private Socket socket;
    private Sender sender;
    private Receiver receiver;
    private Administrator administrator;

    public ClientThread() {
    }

    public ClientThread(Socket clientSocket) {
        this.socket = clientSocket;
    }

    public Socket getSocket() {
        return socket;
    }

    public void setAdministrator(Administrator administrator) {
        this.administrator = administrator;
    }

    public Administrator getAdministrator() {
        return administrator;
    }

    @Override
    public void run() {
        Request request = new Request();
        Response response = new Response();
        receiver = new Receiver(socket);
        sender = new Sender(socket);

        while (!socket.isClosed()) {
            try {
                request = (Request) receiver.receive();
                response = new Response();

                try {
                    switch (request.getOperation()) {

//                        OPSTE
                        case SO_SELECT_ADMINISTRATOR:
                            Administrator primljeniAdministrator = (Administrator) request.getObject();
                            Administrator administratorIzBaze = SOSelectAdministrator(primljeniAdministrator);

                            mapaUlogovanihAdministratora.put(administratorIzBaze, socket);
                            this.administrator = administratorIzBaze;

                            response.setObject(administratorIzBaze);
                            break;
                        case LOGOUT:
                            ServerController.ukloniAdministratoraIzMape((String) request.getObject());
                            break;
                        case SO_SELECT_LISTA_TIPOVA:
                            response.setObject(SOSelectListaTipova());
                            break;
                        case SO_SELECT_LISTA_PROIZVODJACA:
                            response.setObject(SOSelectListaProizvodjaca());
                            break;

//                            DOGADJAJ
                        case SO_DELETE_DOGADJAJ:
                            SODeleteDogadjaj((Dogadjaj) request.getObject());
                            break;
                        case SO_INSERT_DOGADJAJ:
                            SOInsertDogadjaj((Dogadjaj) request.getObject());
                            break;
                        case SO_SELECT_DOGADJAJ:
                            response.setObject(SOSelectDogadjaj((Dogadjaj) request.getObject()));
                            break;
                        case SO_SELECT_LISTA_DOGADJAJA:
                            response.setObject(SOSelectListaDogadjaja());
                            break;
                        case SO_SELECT_LISTA_DOGADJAJA_PO_KRITERIJUMU:
                            response.setObject(SOSelectListaDogadjajaPoKriterijumu((String) request.getObject()));
                            break;
                        case SO_UPDATE_DOGADJAJ:
                            response.setObject(SOUpdateDogadjaj((Dogadjaj) request.getObject()));
                            break;

//                            UREDJAJ
                        case SO_DELETE_UREDJAJ:
                            SODeleteUredjaj((Uredjaj) request.getObject());
                            break;
                        case SO_INSERT_UREDJAJ:
                            SOInsertUredjaj((Uredjaj) request.getObject());
                            break;
                        case SO_SELECT_LISTA_UREDJAJA:
                            response.setObject(SOSelectListaUredjaja());
                            break;
                        case SO_SELECT_LISTA_UREDJAJA_PO_KRITERIJUMU:
                            response.setObject(SOSelectListaUredjajaPoKriterijumu((String) request.getObject()));
                            break;
                        case SO_SELECT_UREDJAJ:
                            response.setObject(SOSelectUredjaj((Uredjaj) request.getObject()));
                            break;
                        case SO_UPDATE_UREDJAJ:
                            response.setObject(SOUpdateUredjaj((Uredjaj) request.getObject()));
                            break;

//                            ZADUZENJE
                        case SO_DELETE_ZADUZENJA:
                            SODeleteZaduzenja((ArrayList<Zaduzenje>) request.getObject());
                            break;
                        case SO_INSERT_ZADUZENJA:
                            SOInsertZaduzenja((ArrayList<Zaduzenje>) request.getObject());
                            break;
                        case SO_SELECT_LISTA_ZADUZENJA:
                            response.setObject(SOSelectListaZaduzenja());
                            break;
                        case SO_UPDATE_ZADUZENJA:
                            SOUpdateZaduzenja((ArrayList<Zaduzenje>) request.getObject());
                            break;
                    }
                } catch (Exception e) {
                    response.setException(e);
                } finally {
                    sender.send(response);
                }

            } catch (Exception ex) {
                System.out.println("Server ne moze da primi zahtev!");
                try {
                    sender.send(response);
                } catch (Exception ex1) {
                    response.setException(new Exception("Server ne moze da posalje odgovor!"));
                    break;
                }
            }
        }
    }
}
