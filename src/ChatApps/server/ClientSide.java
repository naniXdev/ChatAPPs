package ChatApps.server;

import ChatApps.model.Message;

import java.io.*;
import java.net.Socket;

public class ClientSide implements Runnable {

    private final Socket socket;
    private final UserRegistry registry;
    private String username;

    public ClientSide(Socket socket, UserRegistry registry) {
        this.socket = socket;
        this.registry = registry;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true)
        ) {
            out.println("ENTER_USERNAME");
            username = in.readLine();

            if (!registry.addUser(username, out)) {
                out.println("USERNAME_TAKEN");
                return;
            }

            registry.broadcast(username + " joined the chat");

            String line;
            while ((line = in.readLine()) != null) {
                Message msg = new Message(username, line);
                registry.broadcast(msg.format());
            }
        } catch (IOException ignored) {
        } finally {
            registry.removeUser(username);
            registry.broadcast(username + " left the chat");
        }
    }
}

