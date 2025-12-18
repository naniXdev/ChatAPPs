package ChatApps.ui;

import ChatApps.client.ChatClient;
import ChatApps.client.MessageListener;

import javax.swing.*;
import java.awt.*;

public class ChatClientUI {

    public static void main(String[] args) throws Exception {

        // Step 1: Ask username
        String username = JOptionPane.showInputDialog("Enter username:");

        // Step 2: Connect to server (make sure server is running)
        ChatClient client = null;
        while (client == null) {
            try {
                client = new ChatClient("localhost", 9000);
            } catch (Exception e) {
                System.out.println("Server not ready yet. Retrying in 1 second...");
                Thread.sleep(1000);
            }
        }

        // Step 3: Prepare UI
        JTextPane chatArea = new JTextPane();
        chatArea.setEditable(false);
        chatArea.setForeground(new Color(0, 102, 204));

        JTextField input = new JTextField();
        JButton send = new JButton("Send");

        JFrame frame = new JFrame("Kazs ChatApp");
        frame.setLayout(new BorderLayout());

        frame.add(new JScrollPane(chatArea), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(input, BorderLayout.CENTER);
        bottom.add(send, BorderLayout.EAST);

        frame.add(bottom, BorderLayout.SOUTH);

        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Step 4: Send username to server
        client.send(username);

        // Step 5: Start listening thread
        new Thread(new MessageListener(client.getIn(), chatArea)).start();

        // Step 6: Send messages
        ChatClient finalClient = client;
        send.addActionListener(e -> {
            finalClient.send(input.getText());
            input.setText("");
        });
        input.addActionListener(e -> send.doClick());
    }
}
