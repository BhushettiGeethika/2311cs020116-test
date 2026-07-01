import java.io.*;
import java.util.*;

class Notification {
    String message;
    int priority;

    Notification(String message, int priority) {
        this.message = message;
        this.priority = priority;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader("notifications.txt"));

        List<Notification> list = new ArrayList<>();

        String line;

        while ((line = br.readLine()) != null) {

            String[] parts = line.split(",");

            String message = parts[0];
            int priority = Integer.parseInt(parts[1]);

            list.add(new Notification(message, priority));
        }

        br.close();

        list.sort((a, b) -> b.priority - a.priority);

        int limit = Math.min(10, list.size());

        System.out.println("Top 10 Notifications:");

        for (int i = 0; i < limit; i++) {
            System.out.println(list.get(i).message + " - " + list.get(i).priority);
        }
    }
}