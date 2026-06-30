import java.io.*;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ClientHandler implements Runnable {

    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        String threadName = Thread.currentThread().getName();
        System.out.println("Client connecté : "  + socket.getInetAddress().getHostAddress());

        System.out.println("Thread "+ threadName + " traite le client " + socket.getInetAddress().getHostAddress());

        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        ) {

            out.println("Bienvenue sur le serveur !");
            out.println("Tapez hello, time ou bye");

            String message;

            while ((message = in.readLine()) != null) {

                System.out.println("Message reçu : " + message);
                System.out.println("[" + threadName + "] " + socket.getInetAddress().getHostAddress() + " -> " + message);

                switch (message.toLowerCase()) {

                    case "hello":
                        out.println("Bonjour client !");
                        break;

                    case "time":
                        DateTimeFormatter formatter =
                                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

                        out.println(LocalDateTime.now().format(formatter));
                        break;

                    case "bye":
                        out.println("Connexion fermée");
                        socket.close();
                        return;

                    default:
                        out.println("Message reçu : " + message);
                }
            }

        } catch (IOException e) {

            System.out.println("Client déconnecté.");

        } finally {

            try {
                socket.close();
            } catch (IOException e) {
            }

            System.out.println("Fin du traitement par "
                    + Thread.currentThread().getName());
        }
    }
}