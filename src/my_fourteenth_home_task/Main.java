package my_fourteenth_home_task;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        List<String> firstClients = List.of("Anya", "Sveta", "Olya", "Alexandra", "Ruslana", "Olesya", "Vika");

        Queue<String> clientsQueue = new ArrayDeque<>(firstClients);

        while (!clientsQueue.isEmpty()) {
            String client = clientsQueue.poll();
            System.out.println(client + " сделала новый маникюр.");
            if (Math.random() < 0.5) {
                String friendName = "a friend of " + client;
                clientsQueue.offer(friendName);
            }
        }
    }
}

