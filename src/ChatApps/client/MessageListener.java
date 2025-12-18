package ChatApps.client;

import javax.swing.*;
import java.io.BufferedReader;

public class MessageListener implements Runnable {

    private final BufferedReader in;
    private final JTextPane area;

    public MessageListener(BufferedReader in, JTextPane area) {
        this.in = in;
        this.area = area;
    }

    @Override
    public void run() {
        try {
            String msg;
            while ((msg = in.readLine()) != null) {
                area.setText(area.getText() + msg + "\n");
            }
        } catch (Exception ignored) {}
    }
}
