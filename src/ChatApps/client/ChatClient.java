package ChatApps.client;

import java.io.*;
import java.net.Socket;

public class ChatClient {

    private final Socket socket;
    private final PrintWriter out;
    private final BufferedReader in;

    public ChatClient(String host, int port) throws IOException {
        socket = new Socket(host, port);
        out = new PrintWriter(socket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    }

    public BufferedReader getIn() {
        return in;
    }

    public void send(String msg) {
        out.println(msg);
    }
}
