package ChatApps.model;

import java.time.LocalTime;

public class Message {
    private final String sender;
    private final String content;
    private final LocalTime time;

    public Message(String sender, String content) {
        this.sender = sender;
        this.content = content;
        this.time = LocalTime.now();
    }

    public String format() {
        return "[" + time.getHour() + ":" +
                String.format("%02d", time.getMinute()) +
                "] " + sender + ": " + content;
    }
}

