/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thread;

import controller.ServerController;
import domain.Administrator;
import form.ServerForm;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;


public class ServerThread extends Thread {

    private ServerSocket serverSocket;
    private ServerForm serverForm;

    public ServerThread(ServerSocket serverSocket, ServerForm serverForm) throws Exception {
        try {
            serverSocket = new ServerSocket(9000);
            this.serverSocket = serverSocket;
            this.serverForm = serverForm;
        } catch (IOException ex) {
            throw new Exception("Server se ne moze povezati na port 9000!");
        }
    }

    public ServerSocket getServerSocket() {
        return serverSocket;
    }

    @Override
    public void run() {
        try {
            while (!serverSocket.isClosed()) {
                Socket clientSocket = serverSocket.accept();
                
                ClientThread noviAdministrator = new ClientThread(clientSocket);
                noviAdministrator.start();
            }
        } catch (IOException ex) {
            System.out.println("Server je zaustavljen!");
        }
        zaustaviSveAdministratore();
    }

    public void zaustaviServer() {
        try {
            serverSocket.close();
        } catch (IOException ex) {
            Logger.getLogger(ServerThread.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void zaustaviSveAdministratore() {
        try {
            for (Map.Entry<Administrator, Socket> entry : ServerController.mapaUlogovanihAdministratora.entrySet()) {
                Administrator a = entry.getKey();
                Socket s = entry.getValue();
                ServerController.mapaUlogovanihAdministratora.remove(a);
                s.close();
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Server ne može da zaustavi sve administratore!", "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
}
