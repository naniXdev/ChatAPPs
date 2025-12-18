package ChatApps.server;

import java.io.PrintWriter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class UserRegistry {

    private final Map<String, PrintWriter> users =
            Collections.synchronizedMap(new HashMap<>());

    public boolean addUser(String username, PrintWriter out) {
        if (users.containsKey(username)) return false;
        users.put(username, out);
        return true;
    }

    public void removeUser(String username) {
        users.remove(username);
    }

    public void broadcast(String message) {
        synchronized (users) {
            for (PrintWriter out : users.values()) {
                out.println(message);
            }
        }
    }

    public Set<String> getUsers() {
        return users.keySet();
    }
}

