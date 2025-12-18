package ChatApps.server;

import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {

    public static final int PORT = 9000;

    public static void main(String[] args) {
        System.out.println("ChatServer running on port " + PORT);
        UserRegistry registry = new UserRegistry();

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket client = serverSocket.accept(); // synchronization point
                new Thread(new ClientSide(client, registry)).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
