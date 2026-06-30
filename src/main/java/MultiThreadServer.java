import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MultiThreadServer {

    private static final int PORT = 5000;

    public static void main(String[] args) {

        ExecutorService pool = Executors.newFixedThreadPool(5);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("====================================");
            System.out.println("Serveur démarré sur le port " + PORT);
            System.out.println("En attente des clients...");
            System.out.println("====================================");

            while (true) {

                Socket clientSocket = serverSocket.accept();

                System.out.println("\nClient connecté : "
                        + clientSocket.getInetAddress().getHostAddress());

                pool.execute(new ClientHandler(clientSocket));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}